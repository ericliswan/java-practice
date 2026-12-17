# Java practice repo

The user is learning Java basics by working through `questions.md`. Answers go in `src/solutions/<level>/` (package `solutions.<level>`), one class per question named `QNN<Title>` (e.g. `src/solutions/l1basics/Q01HelloWorld.java`). One subfolder per level in `questions.md`, named `l<N><level>`: `l1basics`, `l2userinput`, `l3conditionals`, `l4loops`, `l5strings`, then `l6arrays`, `l7methods`, etc. Folder names are lowercase, with no hyphens and no leading digit, since they're Java package names.

## Workflow
1. The user writes their own implementation of a question and asks Claude for feedback.
2. Claude reviews and explains: point out the problems and why they happen, with small snippets. Do not edit or rewrite the user's answer files unless asked; they learn by fixing it themselves.
3. When the user finishes a question and is about to commit, Claude first appends an entry to `learnings.md` covering that question:
   - **What I asked**: the questions the user asked Claude during that question (setup, syntax, concept questions, all of it).
   - **What I learnt**: the concepts and fixes they took away.
   Keep entries short and concise, in plain language, newest at the bottom: about 3 one-line bullets under "What I learnt", key takeaways only, no side tips or extra edge cases. Use the existing entries as the format.
   Commit in two steps: the answer file first (`QNN: <Title>`), then the learnings (`Add QNN learnings`). Don't push unless asked.

## Git & GitHub
- No Claude attribution anywhere: no `Co-Authored-By: Claude` trailers in commits, and no "Generated with Claude Code" lines in PRs, issues, or comments.
