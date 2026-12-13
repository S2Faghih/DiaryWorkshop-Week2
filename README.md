# Diary Android App — Week 2

A Persian, right-to-left (RTL) diary app built with Kotlin and Jetpack Compose. It supports creating, editing, searching, filtering, and locally storing daily memories.

The app was adapted from the Week 1 Expense Tracker starter project. The original Android namespace and application ID (`com.example.expensetracker`) were retained.

## Features

### Memories
- Create a memory with a title, body, mood, and optional marked state.
- Save is enabled only when both the title and body contain non-whitespace text. Leading and trailing whitespace is removed before saving.
- Choose one of three moods:
  - 😊 `شاد` — Happy
  - 😐 `معمولی` — Neutral (default)
  - 😔 `ناراحت` — Sad
- Mark a memory as `نشان‌دار`. On the memory card:
  - Marked memories show a filled yellow star and `نشان‌دار`.
  - Unmarked memories show a hollow star and `عادی`.
- Newly created memories appear at the beginning of the list.
- A successful save displays `خاطره ذخیره شد`.

### Editing and deletion
- Tap a memory card to open the edit form with its existing values.
- Saving an edit updates the existing memory; it does not create a duplicate or change the original creation timestamp.
- Swipe a card to the left or right to reveal the red delete action. The card follows the finger, and the delete icon and `حذف خاطره` label are centered in the revealed area.
- Deletion occurs only when the absolute drag distance is **greater than 50%** of the measured card width. At exactly 50% or less, the card returns to its original position.
- Deletions are saved locally. There is no confirmation dialog or undo action.

### Search, filters, and appearance
- Search memory titles and bodies.
- Filter memories by mood; the mood filter can be combined with search.
- Switch between light and dark themes. Until a preference is selected, the app follows the system theme.
- Change the interface size using `کوچک`, `متوسط`, or `بزرگ`.
- Theme and interface-size preferences are stored locally.
- When no memories match the current list/search/filter state, a centered empty state with a notebook icon is shown.

### Form navigation
- The create/edit form has fixed top actions and a fixed bottom `ذخیره خاطره` button; the central form content scrolls.
- Keyboard insets keep the form controls usable while the keyboard is open.
- Android system Back returns to the list and discards unsaved form changes.

## Technology

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **State:** Android ViewModel and Kotlin StateFlow
- **Memory storage:** Android SharedPreferences with JSON (`org.json`)
- **Theme and size preferences:** SharedPreferences
- **Minimum Android version:** API 24
- **Target Android version:** API 36
- **Compile SDK:** API 36 (minor API level 1)
- **Android Gradle Plugin:** 9.0.1
- **Kotlin:** 2.2.10
- **Java source/target compatibility:** Java 11

Memories and preferences are stored on the device. The diary implementation did not add any Gradle dependencies.

## Project structure

```text
DiaryWorkshop/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/expensetracker/
│           │   ├── MainActivity.kt
│           │   ├── data/
│           │   │   ├── Memory.kt
│           │   │   ├── MemoryStore.kt
│           │   │   ├── Mood.kt
│           │   │   └── UserPreferences.kt
│           │   └── ui/
│           │       ├── diary/
│           │       │   ├── DiaryListScreen.kt
│           │       │   ├── DiaryListViewModel.kt
│           │       │   └── MemoryFormScreen.kt
│           │       └── theme/
│           │           ├── Color.kt
│           │           ├── Theme.kt
│           │           └── Type.kt
│           └── res/
│               ├── drawable/
│               │   ├── ic_delete.xml
│               │   ├── ic_notebook.xml
│               │   ├── ic_star_filled.xml
│               │   └── ic_star_outline.xml
│               ├── values/
│               └── xml/
├── evidence/
├── gradle/
├── AGENTS.md
├── README.md
├── Week2_PRD_SPEC.md
├── Week2_Plan.md
├── Week2_Observation_Log.md
└── Week2_AgentUsageLog.md
```

## Build

Open the `DiaryWorkshop` folder in Android Studio, or run the Gradle wrapper from the project root (the folder containing `settings.gradle.kts`).

**Windows PowerShell**
```powershell
.\gradlew.bat :app:assembleDebug
```

**Windows Command Prompt**
```bat
gradlew.bat :app:assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

A copy of the APK is also included at the root of the full submission archive as `app-debug.apk`.

## Build verification

The final recorded debug build, after the swipe-direction and marked/unmarked star corrections, completed successfully:

```text
> Task :app:compileDebugKotlin
> Task :app:assembleDebug
BUILD SUCCESSFUL in 11s
```

The recorded build details are in [`evidence/build-result.txt`](evidence/build-result.txt). This is build and APK-packaging evidence; it does not represent a unit-test or instrumentation-test run.

## Screenshots and demo

The project-level `evidence/` folder contains:

- `01_home_saved_memory.png` — home screen with a saved memory
- `02_new_memory_form.png` — new-memory form
- `03_home_empty_state.png` — empty-list state
- `04_new_memory_form_focused.png` — form with a focused input
- `05_swipe_delete_action.png` — revealed swipe-to-delete action
- `build-result.txt` — final Gradle build record

In the full submission archive, the additional screenshots are in `Screenshots&Video/`, the demo recording is `DiaryWorkshop.mp4`, and the packaged debug APK is `app-debug.apk`. These three items are stored at the submission-archive root, outside `Source_Code/DiaryWorkshop/`.

## Workshop documents

- `Week2_PRD_SPEC.md` — requirements, acceptance criteria, and implementation decisions.
- `Week2_Plan.md` — implementation plan and completion record.
- `Week2_Observation_Log.md` — reference-app observations, implementation behavior, and observation limits.
- `Week2_AgentUsageLog.md` — agent workflow, prompts/decisions, changed files, and verification record.
- `AGENTS.md` — project-specific instructions used during implementation.
- `.opencode/skills/review-acceptance-criteria/SKILL.md` — the project skill for turning vague requirements into testable acceptance criteria.
