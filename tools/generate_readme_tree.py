#!/usr/bin/env python3
"""Generate a clickable resource-folder tree in README.md."""

from __future__ import annotations

import argparse
import os
import re
import tempfile
from pathlib import Path
from urllib.parse import quote


ROOT = Path(__file__).resolve().parent.parent
README = ROOT / "README.md"
RESOURCE_ROOTS = ("Licence", "Master", "Moodle saves")
START = "<!-- BEGIN GENERATED FOLDER TREE -->"
END = "<!-- END GENERATED FOLDER TREE -->"
SUBJECT_START = "<!-- BEGIN GENERATED SUBJECT TREE -->"
SUBJECT_END = "<!-- END GENERATED SUBJECT TREE -->"


def write_text(path: Path, content: str) -> None:
    """Atomically write UTF-8 text next to its destination."""
    temporary_path: Path | None = None
    try:
        with tempfile.NamedTemporaryFile(
            mode="w",
            encoding="utf-8",
            newline="\n",
            dir=path.parent,
            prefix=f".{path.name}.",
            suffix=".tmp",
            delete=False,
        ) as temporary_file:
            temporary_path = Path(temporary_file.name)
            temporary_file.write(content)
        os.replace(temporary_path, path)
    finally:
        if temporary_path is not None:
            temporary_path.unlink(missing_ok=True)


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
        total += sum(
            name != "README.md"
            or SUBJECT_START
            not in (Path(current) / name).read_text(encoding="utf-8", errors="ignore")
            for name in files
        )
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


def subject_directories() -> list[Path]:
    subjects = []
    for root_name in RESOURCE_ROOTS[:2]:
        root = ROOT / root_name
        if not root.is_dir():
            continue
        for level in child_directories(root):
            subjects.extend(child_directories(level))
    return subjects


def render_subject_tree(subject: Path) -> str:
    def subject_folder_url(path: Path) -> str:
        relative = path.relative_to(subject).as_posix()
        return "./" + quote(relative, safe="/") + "/"

    lines = [
        f"# {markdown_label(subject.name)}",
        "",
        "[← Retour au README principal](../../../README.md)",
        "",
        f"**Parcours :** {markdown_label(subject.parent.parent.name)} / "
        f"{markdown_label(subject.parent.name)} / {markdown_label(subject.name)}",
        "",
        SUBJECT_START,
    ]

    def add_children(parent: Path, depth: int) -> None:
        for child in child_directories(parent):
            lines.append(
                f"{'  ' * depth}- [{markdown_label(child.name)}]({subject_folder_url(child)})"
            )
            add_children(child, depth + 1)
        try:
            files = sorted(
                (
                    item
                    for item in parent.iterdir()
                    if item.is_file()
                    and not item.name.startswith(".")
                    and item.name != "README.md"
                ),
                key=lambda item: (item.name.casefold(), item.name),
            )
        except OSError as error:
            raise RuntimeError(f"Impossible de lire le dossier {parent}: {error}") from error
        for item in files:
            relative = item.relative_to(subject).as_posix()
            lines.append(
                f"{'  ' * depth}- [{markdown_label(item.name)}]"
                f"({quote('./' + relative, safe='./')})"
            )

    add_children(subject, 0)
    if not child_directories(subject) and not any(
        item.is_file() and item.name != "README.md" and not item.name.startswith(".")
        for item in subject.iterdir()
    ):
        lines.append("- Aucun contenu.")
    lines.extend([SUBJECT_END, ""])
    return "\n".join(lines)


def update_subject_readme(subject: Path, max_depth: int) -> None:
    readme = subject / "README.md"
    generated = render_subject_tree(subject)
    if not readme.exists():
        write_text(readme, generated)
        return

    original = readme.read_text(encoding="utf-8")
    if SUBJECT_START in original or SUBJECT_END in original:
        if SUBJECT_START not in original or SUBJECT_END not in original:
            raise RuntimeError(f"Marqueurs incomplets dans {readme}")
        start = original.index(SUBJECT_START)
        end = original.index(SUBJECT_END, start) + len(SUBJECT_END)
        generated_start = generated.index(SUBJECT_START) + len(SUBJECT_START)
        generated_end = generated.index(SUBJECT_END, generated_start)
        body = generated[generated_start:generated_end]
        updated = original[:start] + SUBJECT_START + body + SUBJECT_END + original[end:]
        if updated != original:
            write_text(readme, updated)
        return

    # Keep existing author-written README content and append the generated tree.
    write_text(readme, original.rstrip() + "\n\n" + generated)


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
        default=3,
        help="profondeur affichée à partir de Licence/Master (défaut : 3)",
    )
    args = parser.parse_args()
    if args.depth < 1:
        parser.error("--depth doit être supérieur ou égal à 1")

    original = README.read_text(encoding="utf-8")
    updated = replace_section(original, render_tree(args.depth))
    if updated != original:
        write_text(README, updated)
    subjects = subject_directories()
    for subject in subjects:
        update_subject_readme(subject, args.depth)
    print(
        f"Arborescence actualisée dans {README.relative_to(ROOT)} et "
        f"{len(subjects)} README de matières (profondeur {args.depth})."
    )


if __name__ == "__main__":
    main()
