# Diary — PRD and Functional Specification

**Updated:** 2026-12-13  
**Reference:** Diary (دفتر خاطرات)  
**Observation method:** Manual black-box interaction only; no APK inspection or reverse engineering.

## 1. Goal and scope

Build a Persian RTL diary application that lets a user create, view, edit, search, filter, and locally retain daily memories. The core user flow is:

`Home → New memory → Validate → Save → Home/card → Edit → Save update → Reopen app`

The implemented app also includes mood filtering, search, marked state, theme and size preferences, and swipe-to-delete. The project preserves the starter architecture and theme infrastructure and does not add new Gradle dependencies.

## 2. Context and constraints

- Starter: Kotlin + Jetpack Compose Android project.
- Preserve the existing package and theme infrastructure where practical.
- Use Persian labels and RTL layout.
- Do not add dependencies without approval.
- Do not access, decompile, or reverse-engineer the reference APK.
- Do not read credentials or `local.properties`.
- Use small implementation steps, review changed files, and run the Gradle wrapper after code changes.
- Local storage uses Android `SharedPreferences` and `org.json`; theme and size preferences are stored locally as well.

## 3. Observed reference behavior

Only the following statements describe behavior observed or reported during manual interaction with the reference app:

- Home shows the title `دفتر خاطرات`, subtitle `خاطره‌های روزانه`, a plus button, a memory count, and an empty-state message.
- The new-memory form contains `عنوان`, `متن خاطره`, three moods (`شاد` / `معمولی` / `ناراحت`), and a `نشان‌دار` switch.
- In the supplied form screenshots, `معمولی` is selected initially and the marked switch is off.
- Save remains disabled when both fields are empty, when only the title is entered, and when only the body is entered.
- With a valid title and body, saving returns to the home screen and displays the saved memory.
- A memory card displays its title, body, date/time, mood emoji and label; a marked memory displays a star/marked indication.
- Saved memories remain after the app is closed and reopened.
- Tapping a saved card opens an editing screen. The exact reference edit-save behavior was not separately established.
- Search and mood filtering work in the reference app, based on the user's manual test.
- Swiping in either direction invokes the red delete action and deletes the memory, based on the user's manual test. The exact reference threshold was not measured.
- The reference UI includes theme and size controls. Exact size values and all persistence details were not established by observation.

## 4. Implementation decisions (not claims about reference behavior)

The following choices describe this implementation and must not be confused with observed reference behavior:

- Save is enabled only when both title and body contain at least one non-whitespace character. The stored strings are trimmed.
- New memories are inserted at the top of the list.
- Memory data is stored as JSON in `SharedPreferences`; the app loads it when the ViewModel is initialized.
- Editing updates the existing memory by its original ID, preserves its creation timestamp, and does not create a duplicate.
- Back from the create/edit form discards unsaved changes.
- Swipe deletion uses the measured card width and the strict condition `abs(dragOffset) > width / 2`. Exactly 50% does not delete. Velocity does not override this distance condition.
- Deletion is persisted, with no confirmation dialog and no undo action.
- Search matches the title or body; when a mood filter is selected, search and mood are combined.
- Theme and size preferences are saved locally.

## 5. Acceptance criteria for the implemented app

These criteria are testable against this implementation. Where a criterion represents an implementation choice rather than observed reference behavior, that is stated above.

| ID | Given | When | Then |
|---|---|---|---|
| AC01 | No memories are stored | The home screen opens | The count is zero and the centered empty state is displayed. |
| AC02 | The home screen is visible | The user taps `+` | The new-memory form opens with title, body, mood options, and marked switch. |
| AC03 | The new-memory form is open | Both fields are empty | Save is disabled and no memory is created. |
| AC04 | The new-memory form is open | Only the title is entered | Save remains disabled. |
| AC05 | The new-memory form is open | Only the body is entered | Save remains disabled. |
| AC06 | Both fields contain non-whitespace text | The user saves | One memory is stored, the app returns home, the count increases, and the success message appears. |
| AC07 | A new-memory form has just opened | The user inspects default controls | `معمولی` is selected and the marked switch is off. |
| AC08 | A memory is saved as marked | Its card is displayed | The card shows a filled yellow star and `نشان‌دار`. |
| AC09 | A memory is saved as unmarked | Its card is displayed | The card shows a hollow star and `عادی`, not `نشان‌دار`. |
| AC10 | A memory card is visible | The user taps the card | The edit form opens with the memory's existing values. |
| AC11 | An existing memory is being edited | The user saves changes | The same ID is updated; no duplicate is created and the original creation timestamp is preserved. |
| AC12 | A memory has been saved | The app is closed and reopened | The memory remains available. |
| AC13 | Several memories are stored | The user enters text in search | Cards whose title or body matches the query are shown. |
| AC14 | Several memories with different moods are stored | The user selects a mood filter | Only memories with the selected mood are shown; search can be combined with the mood filter. |
| AC15 | A theme or size option is changed | The app is restarted | The selected preference is restored. |
| AC16 | A memory card is displayed | The user drags it left or right | The card follows the finger and the red delete action appears on the exposed side. |
| AC17 | A memory card is displayed | The user releases at 50% of its measured width or less | The card returns to its original position and the memory remains. |
| AC18 | A memory card is displayed | The user releases after dragging more than 50% of its measured width | The memory is deleted and the deletion is persisted. |
| AC19 | A create/edit form is open | The user presses the app Back action or system Back after the IME is dismissed | The form closes without saving unsaved changes. |
| AC20 | The form content is longer than the available screen height | The user scrolls the form or opens the keyboard | The central form content scrolls while the top actions and bottom save button remain fixed and usable. |

## 6. Remaining unknowns / limits of observation

- Exact whitespace-only validation behavior of the reference app.
- Maximum title/body lengths and duplicate-title handling.
- Exact reference ordering rule and date/time formatting beyond the visible local timestamp.
- Whether the reference app preserves theme and size preferences after restart.
- Exact reference swipe threshold, velocity handling, and undo behavior.
- Exact colors, elevation values, and icon assets used internally by the reference.

These unknowns are not filled with assumptions. Where the implementation needed a decision, the decision is listed in Section 4.

## 7. Expected deliverables

- Kotlin/Compose implementation and a short summary of the changes.
- This PRD/spec with at least five testable acceptance criteria.
- An implementation plan and agent-usage log.
- Git commit or diff.
- Real Gradle build evidence and device screenshots/demo video.
