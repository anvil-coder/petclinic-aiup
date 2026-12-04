# Working with this Anvil Coder project

This repository is maintained collaboratively by humans and Anvil Coder — an
AI-driven software factory. **Documents are the source of truth; tickets are work orders.**

## How to get started

1. **Describe the application** in `docs/project.md` (vision, goals, constraints).
2. **Fill in what you know:**
   - Complete requirements → `docs/spec/` (one chapter per file: `01-…`, `02-…`)
   - Architecture ideas/decisions → `docs/architecture.md`
   Whatever you leave empty, the factory will elaborate as its first stories.
3. **Commit and push** to the default branch — the factory reads these documents on every
   planning run (chapter outlines feed the decomposition; agents read the full text).

## How work flows

- Create **Epics** (feature areas) and **User Stories** on the project's board in the Anvil Coder cockpit (`/tickets/PETC`).
- Move a story to **“Ready for Development”** on the board — that is the trigger; the factory plans, generates, validates and opens a
  **pull request** (branch `df/<ticket>`).
- The stories of an epic collect on the epic branch `df/epic-<EPIC>`; the epic's pull request against the default branch is where you decide — one review per epic, not one per story.
- To request changes, comment **`@anvil-coder <your feedback>`** on the story in the cockpit (the box under its history). The factory runs an
  incremental follow-up on a new branch `df/<ticket>-<n>` with its own pull request.
- **Bug**-typed tickets run a shortened pipeline (no architecture phase).
- The story moves to **“To Verify”** when all sub-tasks are done; a human closes it.

## Ground rules

- Never commit secrets. The factory works tokenless via a git proxy.
- Keep documents current — they steer every future planning run.
