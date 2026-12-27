# qbit-help

Level: Installed by others

## Before editing

Read [README.md](README.md) for setup and conventions on this branch.
Apply the existing project instructions in [CLAUDE-NOTES.md](CLAUDE-NOTES.md).
Edit the notes when project rules change. Keep `CLAUDE.md` as the single `@AGENTS.md` import.

## Where to work

Start in `src/`. Check dependencies and build plugins in `pom.xml`.
Use `checkstyle/` for style rules.
Review `docs/` when changing public behavior or configuration.
Check help bundles against the QQQ version pinned in this branch before changing bundle APIs.

## Checks

Run `./mvnw verify` from the Maven project root.
Update `CHANGELOG.md` for user-visible changes.
Run `git diff --check` and report failed or skipped checks, including any missing prerequisites.

## Differences

Use the Maven wrapper in this branch so local Maven upgrades cannot change the build.
