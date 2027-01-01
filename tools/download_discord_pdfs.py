#!/usr/bin/env python3
"""Download PDF attachments from Discord channels the bot can access.

Required environment variables:
    DISCORD_BOT_TOKEN
    DISCORD_GUILD_ID

The default output directory is outside the repository so downloaded
materials are not accidentally added to a public GitHub repository.
"""

from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import sys
import tempfile
import time
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path
from typing import Any


API_ROOT = "https://discord.com/api/v10"
ALLOWED_CDN_HOSTS = {"cdn.discordapp.com", "media.discordapp.net"}
MESSAGE_CHANNEL_TYPES = {0, 5, 10, 11, 12, 15, 16}
PARENT_CHANNEL_TYPES = {0, 5, 15, 16}
CHUNK_SIZE = 1024 * 1024
MANIFEST_NAME = "discord-pdfs.jsonl"


class DiscordApiError(RuntimeError):
    def __init__(self, status: int, message: str):
        super().__init__(message)
        self.status = status


def safe_component(value: str, fallback: str) -> str:
    cleaned = re.sub(r'[<>:"/\\|?*\x00-\x1f]', "_", value)
    cleaned = cleaned.strip().rstrip(".")
    if not cleaned:
        cleaned = fallback
    if cleaned.upper() in {
        "CON", "PRN", "AUX", "NUL",
        *(f"COM{i}" for i in range(1, 10)),
        *(f"LPT{i}" for i in range(1, 10)),
    }:
        cleaned = "_" + cleaned
    return cleaned[:120]


def default_output() -> Path:
    base = Path(os.environ.get("LOCALAPPDATA", str(Path.home())))
    return base / "OpenCode" / "Discord-PDF-a-trier"


class DiscordClient:
    def __init__(self, token: str, timeout: int = 90):
        self.token = token
        self.timeout = timeout

    def request(self, path: str, params: dict[str, Any] | None = None) -> Any:
        url = API_ROOT + path
        if params:
            url += "?" + urllib.parse.urlencode(params)
        request = urllib.request.Request(
            url,
            headers={
                "Authorization": f"Bot {self.token}",
                "Accept": "application/json",
                "User-Agent": "DiscordBot (resource-pdf-collector, 1.0)",
            },
        )
        for attempt in range(6):
            try:
                with urllib.request.urlopen(request, timeout=self.timeout) as response:
                    body = response.read()
                    if not body:
                        return None
                    return json.loads(body.decode("utf-8"))
            except urllib.error.HTTPError as error:
                message = error.read(2048).decode("utf-8", errors="replace")
                if error.code == 429:
                    try:
                        data = json.loads(message)
                        delay = float(data.get("retry_after", 1))
                    except (ValueError, TypeError):
                        delay = float(error.headers.get("Retry-After", "1"))
                    time.sleep(max(delay, 1))
                    continue
                if error.code >= 500 and attempt < 5:
                    time.sleep(min(2**attempt, 30))
                    continue
                raise DiscordApiError(
                    error.code, f"Discord API {error.code} pour {path}: {message}"
                ) from error
            except (urllib.error.URLError, TimeoutError) as error:
                if attempt < 5:
                    time.sleep(min(2**attempt, 30))
                    continue
                raise RuntimeError(f"Erreur réseau pour {path}: {error}") from error
        raise RuntimeError(f"Trop de tentatives pour {path}")


def channel_record(channel: dict[str, Any], parent_name: str | None = None) -> dict[str, Any]:
    parent_id = channel.get("parent_id")
    return {
        "id": str(channel["id"]),
        "name": str(channel.get("name") or f"channel-{channel['id']}"),
        "type": int(channel.get("type", -1)),
        "parent_id": str(parent_id) if parent_id else None,
        "parent_name": parent_name,
    }


def get_channels(
    client: DiscordClient,
    guild_id: str,
    selected_ids: set[str] | None,
    include_archived: bool,
) -> dict[str, dict[str, Any]]:
    channels_raw = client.request(f"/guilds/{guild_id}/channels")
    parents: dict[str, dict[str, Any]] = {}
    private_archives_denied: list[str] = []
    for channel in channels_raw:
        if int(channel.get("type", -1)) in PARENT_CHANNEL_TYPES:
            parents[str(channel["id"])] = channel_record(channel)

    message_channels: dict[str, dict[str, Any]] = {}
    for channel_id, channel in parents.items():
        if int(channel["type"]) in {0, 5}:
            message_channels[channel_id] = channel

    active = client.request(f"/guilds/{guild_id}/threads/active")
    for thread in active.get("threads", []):
        record = channel_record(
            thread, parents.get(str(thread.get("parent_id")), {}).get("name")
        )
        if record["type"] in MESSAGE_CHANNEL_TYPES:
            message_channels[record["id"]] = record

    if include_archived:
        for parent_id, parent in parents.items():
            if selected_ids and parent_id not in selected_ids:
                continue
            for kind in ("public", "private"):
                before: str | None = None
                while True:
                    params: dict[str, Any] = {"limit": 100}
                    if before:
                        params["before"] = before
                    endpoint = (
                        f"/channels/{parent_id}/threads/archived/{kind}"
                    )
                    try:
                        page = client.request(endpoint, params)
                    except DiscordApiError as error:
                        if error.status in {403, 404}:
                            if kind == "private" and error.status == 403:
                                private_archives_denied.append(parent["name"])
                            break
                        raise
                    threads = page.get("threads", [])
                    for thread in threads:
                        record = channel_record(thread, parent["name"])
                        message_channels[record["id"]] = record
                    if not page.get("has_more") or not threads:
                        break
                    oldest = threads[-1]
                    before = oldest.get("thread_metadata", {}).get("archive_timestamp")
                    if not before:
                        break

    if private_archives_denied:
        print(
            f"Discord a refusé la consultation des fils privés archivés pour "
            f"{len(private_archives_denied)} salons parents. Cela ne signifie pas "
            "que ces salons sont privés ; il faut « Gérer les fils » pour vérifier "
            "leurs fils privés archivés.",
            file=sys.stderr,
        )

    if selected_ids:
        message_channels = {
            channel_id: channel
            for channel_id, channel in message_channels.items()
            if channel_id in selected_ids or channel.get("parent_id") in selected_ids
        }
    return message_channels


def message_history(
    client: DiscordClient, channel_id: str, progress_every: int = 0
):
    before: str | None = None
    yielded = 0
    while True:
        params: dict[str, Any] = {"limit": 100}
        if before:
            params["before"] = before
        messages = client.request(f"/channels/{channel_id}/messages", params)
        if not messages:
            return
        for message in messages:
            yielded += 1
            yield message
        before = str(messages[-1]["id"])
        if len(messages) < 100:
            return
        if progress_every and yielded % progress_every == 0:
            print(f"  {yielded} messages consultés…")


def validate_attachment_url(url: str) -> None:
    parsed = urllib.parse.urlparse(url)
    if parsed.scheme != "https" or parsed.hostname not in ALLOWED_CDN_HOSTS:
        raise ValueError("URL de pièce jointe non reconnue comme CDN Discord")


def download_attachment(url: str, destination_dir: Path, max_bytes: int) -> tuple[Path, str, int]:
    validate_attachment_url(url)
    request = urllib.request.Request(
        url,
        headers={"User-Agent": "resource-pdf-collector/1.0"},
    )
    with urllib.request.urlopen(request, timeout=180) as response:
        declared = response.headers.get("Content-Length")
        if declared and max_bytes and int(declared) > max_bytes:
            raise ValueError(f"fichier supérieur à la limite de {max_bytes} octets")
        digest = hashlib.sha256()
        size = 0
        temp_path: Path | None = None
        try:
            with tempfile.NamedTemporaryFile(
                mode="wb", prefix=".discord-download-", suffix=".tmp",
                dir=destination_dir, delete=False,
            ) as output:
                temp_path = Path(output.name)
                while chunk := response.read(CHUNK_SIZE):
                    size += len(chunk)
                    if max_bytes and size > max_bytes:
                        raise ValueError(f"fichier supérieur à la limite de {max_bytes} octets")
                    digest.update(chunk)
                    output.write(chunk)
            with temp_path.open("rb") as downloaded:
                if downloaded.read(5) != b"%PDF-":
                    raise ValueError("la pièce jointe porte une extension PDF mais n’a pas d’en-tête PDF")
            return temp_path, digest.hexdigest(), size
        except Exception:
            if temp_path and temp_path.exists():
                temp_path.unlink()
            raise


def load_manifest(path: Path) -> tuple[set[str], dict[str, str]]:
    hashes: set[str] = set()
    hash_paths: dict[str, str] = {}
    if not path.is_file():
        return hashes, hash_paths
    with path.open("r", encoding="utf-8") as manifest:
        for line in manifest:
            try:
                record = json.loads(line)
            except json.JSONDecodeError:
                continue
            digest = record.get("sha256")
            saved = record.get("saved_path")
            if digest and saved and (path.parent / saved).is_file():
                hashes.add(digest)
                hash_paths.setdefault(digest, saved)
    return hashes, hash_paths


def write_record(manifest, record: dict[str, Any]) -> None:
    manifest.write(json.dumps(record, ensure_ascii=False) + "\n")
    manifest.flush()


def collect(args: argparse.Namespace) -> int:
    token = os.environ.get("DISCORD_BOT_TOKEN", "").strip()
    guild_id = (args.guild_id or os.environ.get("DISCORD_GUILD_ID", "")).strip()
    if not token:
        raise SystemExit("Définis DISCORD_BOT_TOKEN dans l’environnement.")
    if not guild_id:
        raise SystemExit("Définis DISCORD_GUILD_ID ou passe --guild-id.")

    output = args.output.expanduser().resolve()
    output.mkdir(parents=True, exist_ok=True)
    manifest_path = output / MANIFEST_NAME
    known_hashes, hash_paths = load_manifest(manifest_path)
    selected_ids = set(args.channel_id or [])
    max_bytes = args.max_mib * 1024 * 1024 if args.max_mib else 0

    client = DiscordClient(token)
    channels = get_channels(
        client, guild_id, selected_ids or None, include_archived=not args.no_archived
    )
    print(f"{len(channels)} salons et fils accessibles à parcourir.")
    if not channels:
        print("Aucun salon message accessible. Vérifie le serveur, le bot et ses permissions.")
        return 0

    found = downloaded = duplicates = skipped = errors = 0
    with manifest_path.open("a", encoding="utf-8", newline="\n") as manifest:
        for channel in sorted(channels.values(), key=lambda item: (item["name"].casefold(), item["id"])):
            channel_label = safe_component(
                f"{channel['name']}-{channel['id']}", f"channel-{channel['id']}"
            )
            parent_label = (
                safe_component(channel["parent_name"], "parent")
                if channel.get("parent_name")
                else None
            )
            folder_parts = [parent_label, channel_label] if parent_label else [channel_label]
            destination_dir = output.joinpath(*folder_parts)
            destination_dir.mkdir(parents=True, exist_ok=True)
            print(f"Lecture : {channel.get('parent_name') + ' / ' if channel.get('parent_name') else ''}{channel['name']}")
            try:
                for message in message_history(client, channel["id"]):
                    for attachment in message.get("attachments", []):
                        filename = str(attachment.get("filename") or "attachment")
                        content_type = str(attachment.get("content_type") or "").lower()
                        if not filename.lower().endswith(".pdf") and content_type != "application/pdf":
                            continue
                        found += 1
                        raw_url = attachment.get("url")
                        if not raw_url:
                            skipped += 1
                            continue
                        try:
                            temporary, digest, size = download_attachment(
                                str(raw_url), destination_dir, max_bytes
                            )
                            if digest in known_hashes:
                                temporary.unlink()
                                saved_path = hash_paths.get(digest)
                                duplicates += 1
                                status = "duplicate"
                            else:
                                stem = safe_component(Path(filename).stem, "document")
                                target = destination_dir / f"{stem}.pdf"
                                if target.exists():
                                    target = destination_dir / f"{stem}__{digest[:12]}.pdf"
                                if target.exists():
                                    temporary.unlink()
                                    saved_path = str(target.relative_to(output))
                                    duplicates += 1
                                    status = "duplicate"
                                else:
                                    os.replace(temporary, target)
                                    saved_path = str(target.relative_to(output))
                                    known_hashes.add(digest)
                                    hash_paths[digest] = saved_path
                                    downloaded += 1
                                    status = "downloaded"
                            message_id = str(message.get("id", ""))
                            channel_id = channel["id"]
                            record = {
                                "status": status,
                                "filename": filename,
                                "sha256": digest,
                                "size": size,
                                "saved_path": saved_path,
                                "guild_id": guild_id,
                                "channel_id": channel_id,
                                "channel_name": channel["name"],
                                "message_id": message_id,
                                "message_created_at": message.get("timestamp"),
                                "message_url": (
                                    f"https://discord.com/channels/{guild_id}/{channel_id}/{message_id}"
                                    if message_id else None
                                ),
                                "attachment_id": str(attachment.get("id", "")),
                            }
                            write_record(manifest, record)
                        except (DiscordApiError, OSError, ValueError, RuntimeError) as error:
                            errors += 1
                            write_record(manifest, {
                                "status": "error",
                                "filename": filename,
                                "guild_id": guild_id,
                                "channel_id": channel["id"],
                                "message_id": str(message.get("id", "")),
                                "error": str(error),
                            })
                            print(f"  Ignoré {filename}: {error}", file=sys.stderr)
            except DiscordApiError as error:
                errors += 1
                print(f"  Historique non lisible : {error}", file=sys.stderr)

    print(
        f"Terminé : {found} PDF repérés, {downloaded} téléchargés, "
        f"{duplicates} doublons, {skipped} ignorés, {errors} erreurs."
    )
    if found == 0:
        print(
            "Aucune pièce jointe PDF détectée. Vérifie Message Content Intent "
            "dans le Developer Portal et que les PDF sont bien joints aux messages "
            "(les liens externes ne sont pas téléchargés).",
            file=sys.stderr,
        )
    print(f"Dossier de collecte : {output}")
    print(f"Manifeste : {manifest_path}")
    if errors:
        print(
            "Vérifie les permissions Voir le salon/Lire l’historique, "
            "l’intention Message Content et les erreurs listées ci-dessus.",
            file=sys.stderr,
        )
    return 1 if errors else 0


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description=(
            "Télécharge les pièces jointes PDF des salons Discord visibles par un bot. "
            "Les URL externes ne sont pas téléchargées."
        )
    )
    parser.add_argument(
        "--guild-id",
        help="ID du serveur (sinon variable DISCORD_GUILD_ID)",
    )
    parser.add_argument(
        "--channel-id",
        action="append",
        help="ID d’un salon à inclure ; répétable. Sans cette option, tous les salons visibles.",
    )
    parser.add_argument(
        "--output",
        type=Path,
        default=default_output(),
        help=f"dossier de collecte (défaut : {default_output()})",
    )
    parser.add_argument(
        "--max-mib",
        type=int,
        default=500,
        help="taille maximale par PDF en Mio (défaut : 500 ; 0 = sans limite)",
    )
    parser.add_argument(
        "--no-archived",
        action="store_true",
        help="ne pas parcourir les fils archivés publics/privés accessibles",
    )
    args = parser.parse_args()
    if args.max_mib < 0:
        parser.error("--max-mib doit être positif ou nul")
    return args


def main() -> None:
    try:
        raise SystemExit(collect(parse_args()))
    except DiscordApiError as error:
        print(str(error), file=sys.stderr)
        raise SystemExit(1) from error


if __name__ == "__main__":
    main()
