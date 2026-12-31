#!/usr/bin/env python3
"""Generate a clickable resource-folder tree in README.md."""

from __future__ import annotations

import argparse
import os
import re
from pathlib import Path
from urllib.parse import quote


ROOT = Path(__file__).resolve().parent.parent
README = ROOT / "README.md"
RESOURCE_ROOTS = ("Licence", "Master", "Moodle saves")
START = "<!-- BEGIN GENERATED FOLDER TREE -->"
END = "<!-- END GENERATED FOLDER TREE -->"


def markdown_label(name: str) -> str:
    return name.replace("\\", "\\\\").replace("[", "\\[").replace("]", "\\]")


def folder_url(path: Path) -> str:
    relative = path.relative_to(ROOT).as_posix()
    return "./" + quote(relative, safe="/") + "/"


def child_directories(path: Path) -> list[Path]:
    try:
        children = [
            item
            for item in path.iterdir()
            if item.is_dir() and not item.name.startswith(".")
        ]
    except OSError as error:
        raise RuntimeError(f"Impossible de lire le dossier {path}: {error}") from error
    return sorted(children, key=lambda item: (item.name.casefold(), item.name))


def count_files(path: Path) -> int:
    total = 0
    for current, directories, files in os.walk(path, followlinks=False):
        directories[:] = [name for name in directories if not name.startswith(".")]
        total += len(files)
    return total


def format_count(value: int) -> str:
    return f"{value:,}".replace(",", " ")


def file_label(value: int) -> str:
    return f"{format_count(value)} fichier{'s' if value != 1 else ''}"


def render_tree(max_depth: int) -> str:
    roots = [ROOT / name for name in RESOURCE_ROOTS if (ROOT / name).is_dir()]
    counts = [(root.name, count_files(root)) for root in roots]
    lines = [
        "# Fichier",
        "",
        "",
        "### Statistiques des fichiers",
        "",
        f"- **Total : {file_label(sum(count for _, count in counts))}**",
    ]
    lines.extend(
        f"- **{markdown_label(name)} : {file_label(count)}**"
        for name, count in counts
    )
    lines.extend([
        "",
        START,
    ])

    def add_children(parent: Path, depth: int) -> None:
        if depth >= max_depth:
            return
        for child in child_directories(parent):
            indent = "  " * depth
            label = markdown_label(child.name)
            lines.append(f"{indent}- [{label}]({folder_url(child)})")
            add_children(child, depth + 1)

    for root in roots:
        label = markdown_label(root.name)
        lines.append(f"- [{label}]({folder_url(root)})")
        add_children(root, 1)

    lines.extend([END, ""])
    return "\n".join(lines)


def replace_section(readme: str, generated: str) -> str:
    if START in readme or END in readme:
        if START not in readme or END not in readme:
            raise RuntimeError("Marqueurs de génération incomplets dans README.md")
        start = readme.index(START)
        end = readme.index(END, start) + len(END)
        # Replace the full generated section, including its heading and intro.
        headings = list(re.finditer(r"(?m)^# Fichier[ \t]*$", readme[:start]))
        if not headings:
            raise RuntimeError("La section générée n’est pas sous le titre # Fichier")
        heading = headings[-1].start()
        old_end = end
        if old_end < len(readme) and readme[old_end] == "\n":
            old_end += 1
        return readme[:heading] + generated + readme[old_end:]

    # First run: insert the new section immediately before the author section.
    author = re.search(r"(?m)^#\s+Autheur\s*$", readme)
    if author:
        prefix = readme[: author.start()].rstrip()
        suffix = readme[author.start() :]
        return prefix + "\n\n" + generated + "\n" + suffix
    return readme.rstrip() + "\n\n" + generated


def main() -> None:
    parser = argparse.ArgumentParser(
        description="Génère les liens de dossiers dans la section # Fichier du README."
    )
    parser.add_argument(
        "--depth",
        type=int,
        default=8,
        help="profondeur affichée à partir de Licence/Master (défaut : 8)",
    )
    args = parser.parse_args()
    if args.depth < 1:
        parser.error("--depth doit être supérieur ou égal à 1")

    original = README.read_text(encoding="utf-8")
    updated = replace_section(original, render_tree(args.depth))
    README.write_text(updated, encoding="utf-8", newline="\n")
    print(f"Arborescence actualisée dans {README.relative_to(ROOT)} (profondeur {args.depth}).")


if __name__ == "__main__":
    main()
