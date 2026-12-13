# Diary Android App — Week 2

A Persian, right-to-left (RTL), offline diary application built with Kotlin and Jetpack Compose. The project was adapted from the Week 1 Expense Tracker starter project.

## Features

### Memories
- Create a memory with a title, body, mood, and optional marked state.
- The save action is enabled only when both the title and body contain non-whitespace text. Leading and trailing whitespace is trimmed before saving.
- Choose one of three moods: 😊 `شاد`, 😐 `معمولی`, or 😔 `ناراحت`. The default mood is `معمولی`.
- Mark a memory as `نشان‌دار`. Marked cards show a filled star and `نشان‌دار`; ordinary cards show a hollow star and `عادی`.
- Newly created memories appear at the beginning of the list.
- Memories are stored locally and remain available after the app is restarted.

### Editing and deleting
- Tap a memory card to open the edit form with its current values.
- Saving an edit updates the existing memory rather than creating a duplicate. The original creation timestamp is preserved.
- Swipe a card in either horizontal direction to reveal the delete action.
- A swipe deletes the memory only when the absolute drag distance is greater than 50% of the card width. At 50% or less, the card returns to its original position.
- Deletion is saved locally. There is no confirmation dialog or undo action.

### Search, filters, and appearance
- Search memory titles and bodies.
- Filter memories by mood; search and mood filtering can be used together.
- Switch between light and dark themes.
- Choose a UI size: `کوچک`, `متوسط`, or `بزرگ`.
- Theme and size preferences are stored locally.
- When no memories match the current list or filter, an empty state with a notebook icon is displayed.

### Form navigation
- The top actions and bottom `ذخیره خاطره` button remain fixed while the form content in the middle scrolls.
- The form accounts for the on-screen keyboard.
- Android system Back returns from the create/edit form to the list without saving unsaved changes.

## Technology

- Kotlin
- Jetpack Compose and Material 3
- Android ViewModel and StateFlow
- SharedPreferences and `org.json` for local memory storage
- SharedPreferences for theme and size preferences

The original application ID/package namespace, `com.example.expensetracker`, was retained from the starter project. No additional Gradle dependencies were introduced for the diary functionality.

## Project structure

```text
DiaryWorkshop/
├── app/
│   └── src/main/
│       ├── java/com/example/expensetracker/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── Memory.kt
│       │   │   ├── MemoryStore.kt
│       │   │   ├── Mood.kt
│       │   │   └── UserPreferences.kt
│       │   └── ui/
│       │       ├── diary/
│       │       │   ├── DiaryListScreen.kt
│       │       │   ├── DiaryListViewModel.kt
│       │       │   └── MemoryFormScreen.kt
│       │       └── theme/
│       │           ├── Color.kt
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/
├── evidence/
├── gradle/
├── .opencode/
├── AGENTS.md
├── README.md
├── Week2_PRD_SPEC.md
├── Week2_Plan.md
├── Week2_Model_Plan.md
├── Week2_Observation_Log.md
└── Week2_AgentUsageLog.md
```

## Build and run

Open the `DiaryWorkshop` directory in Android Studio. It is the project root and contains `settings.gradle.kts` and the Gradle wrapper.

On Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```

On Windows Command Prompt:

```bat
gradlew.bat :app:assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Build verification

The final recorded debug build, after the swipe-direction and marked/unmarked star corrections, completed successfully:

```text
> Task :app:compileDebugKotlin
> Task :app:assembleDebug
BUILD SUCCESSFUL in 11s
```

See [`evidence/build-result.txt`](evidence/build-result.txt) for the recorded build details. This confirms compilation and debug APK packaging; it is not a report of unit or instrumentation tests.

## Reference screenshots and project documents

The images in `evidence/` are screenshots of the **original reference diary application**. They were used to observe the reference UI and behavior while developing this project. They are **not screenshots of this implementation**.

The `evidence/` directory also contains `build-result.txt`, which records the final Gradle build result.

Screenshots and the demo video showing the implementation created for this project are separate submission materials; they are not stored in this `evidence/` directory.

Project documentation:

- `Week2_PRD_SPEC.md` — requirements, observed reference behavior, implementation decisions, and acceptance criteria.
- `Week2_Plan.md` — implementation plan and completion record.
- `Week2_Model_Plan.md` — model and planning notes.
- `Week2_Observation_Log.md` — reference-app observations, implementation behavior, and evidence status.
- `Week2_AgentUsageLog.md` — agent workflow, changes, commands, and verification record.
- `AGENTS.md` — project-specific instructions.
- `.opencode/skills/review-acceptance-criteria/SKILL.md` — project skill for converting requirements into testable acceptance criteria.
