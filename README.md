# Diary Android App — Week 2

A Persian, right-to-left (RTL), offline diary application built with Kotlin and Jetpack Compose. The project began from the Week 1 Expense Tracker starter and was adapted into a diary app for the Week 2 black-box replication workshop.

## Implemented functionality

- Create a memory with a title and body.
- Keep Save disabled until both fields contain non-whitespace text; stored text is trimmed. This whitespace rule is an implementation decision, not a confirmed observation of the reference app.
- Select one of three moods: شاد، معمولی، ناراحت. The default mood is معمولی.
- Toggle the نشان‌دار state. Memory cards show a filled yellow star and نشان‌دار for marked memories, and a hollow star and عادی for unmarked memories.
- Save memories locally and restore them after the app is reopened.
- Open an existing memory for editing. Editing updates the original memory ID and preserves its creation timestamp.
- Search memory titles and bodies, and filter by mood.
- Change the theme and text/card size; preferences are stored locally.
- Delete a memory by swiping in either horizontal direction. The card follows the finger, the delete action appears behind the exposed side, and deletion occurs only when the absolute drag distance is strictly greater than 50% of the measured card width. A swipe of exactly 50% returns the card.
- Show a centered empty state with a notebook icon when there are no visible memories.
- Keep the form's top actions and bottom save button fixed while the middle form content scrolls.
- Handle Android system Back while creating or editing a memory; unsaved form changes are discarded.

## Technology and architecture

- Kotlin
- Jetpack Compose and Material 3
- ViewModel and StateFlow for UI state
- Android SharedPreferences and `org.json` for local memory storage
- SharedPreferences-backed theme and size preferences
- No additional Gradle dependencies were introduced for the diary implementation.

The original package name `com.example.expensetracker` was retained to preserve the starter project's structure.

## Main source layout

```text
app/src/main/java/com/example/expensetracker/
├── MainActivity.kt
├── data/
│   ├── Memory.kt
│   ├── MemoryStore.kt
│   ├── Mood.kt
│   └── UserPreferences.kt
├── ui/
│   ├── diary/
│   │   ├── DiaryListScreen.kt
│   │   ├── DiaryListViewModel.kt
│   │   └── MemoryFormScreen.kt
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
└── res/
    ├── drawable/
    │   ├── ic_delete.xml
    │   ├── ic_notebook.xml
    │   ├── ic_star_filled.xml
    │   └── ic_star_outline.xml
    └── values/strings.xml
```

## Build and run

Run the command from the project root (the folder containing `settings.gradle.kts` and `gradlew.bat`).

Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```

Windows Command Prompt:

```bat
gradlew.bat :app:assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

The latest recorded build after the final swipe-direction and star-state corrections is documented in `evidence/build-result.txt` (`BUILD SUCCESSFUL in 11s`). This confirms successful debug compilation and packaging; it is not a report of unit or instrumentation tests.

## Workshop documents and evidence

- `AGENTS.md` — project-specific rules for the coding agent.
- `Week2_PRD_SPEC.md` — product requirements, observed reference behavior, implementation decisions, and testable acceptance criteria.
- `Week2_Plan.md` — implementation steps, relevant files, and verification results.
- `Week2_Observation_Log.md` — manual observations of the reference app, kept separate from implementation behavior.
- `Week2_AgentUsageLog.md` — context, prompts/decisions, changed files, commands, build evidence, and targeted fix.
- `.opencode/skills/review-acceptance-criteria/SKILL.md` — the acceptance-criteria warm-up skill.
- `evidence/` — reference/app screenshots and the demo video. Keep the screenshots and video already prepared for the submission in this folder; their original filenames can be preserved.
- `evidence/build-result.txt` — the recorded final Gradle build result.

## Important notes

- The reference APK was used only for manual interaction and observation. It was not decompiled or reverse-engineered.
- `local.properties`, credentials, Gradle caches, and generated build directories must not be committed.
- Exact reference behavior for whitespace-only input, maximum field lengths, undo, and the reference swipe threshold was not established. The implementation choices for these cases are identified in the PRD rather than presented as observed facts.
