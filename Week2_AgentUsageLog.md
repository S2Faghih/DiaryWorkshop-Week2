# Week 2 — Agent Usage Log

## Skill warm-up (class example; not a Diary observation)

**Vague requirement:** “Invalid amounts are handled correctly.”

**Given / When / Then:** Given the Add Expense form, when the amount is `-5` and the user taps Save, then an error is shown and no new item appears in the list.

**Open question:** Is zero a valid amount?

**Execution record:** The warm-up criterion and open question are retained as the class example. The available session record does not contain a separate `@review-acceptance-criteria` invocation or token/cost output, so none is claimed.

## PRD + Spec

Final document: `Week2_PRD_SPEC.md`.

The specification distinguishes manually observed reference behavior from implementation decisions. It includes more than five testable acceptance criteria and an explicit edge case for whitespace-only input.

## Context given to the agent

- `AGENTS.md` project rules.
- `Week2_PRD_SPEC.md`, observation notes, and the implementation plan.
- Relevant Kotlin/Compose files: data models/store, ViewModel, home screen, form screen, `MainActivity.kt`, and theme infrastructure.
- User-provided screenshots and explicit constraints: preserve architecture/theme, do not add dependencies, do not inspect/decompile the reference APK, ask before implementing unresolved behavior, and build after code changes.

## Prompts, decisions, and approvals

- First inspect project instructions, the PRD, and relevant source files; identify unknowns before editing.
- Propose a small stepwise plan with the intended change, exact files, acceptance criteria, and verification method.
- Implement the diary flow in bounded steps and review each step's changed files.
- Use existing Android APIs (`SharedPreferences` and `org.json`) for local storage; no new Gradle dependency was added.
- Final targeted correction 1: fix the reversed horizontal swipe by using `absoluteOffset` rather than RTL-aware `offset`; preserve the measured strict `> 50%` threshold and existing deletion/persistence logic.
- Final targeted correction 2: show a filled yellow star + `نشان‌دار` for marked memories, and a hollow star + `عادی` for unmarked memories.

## Files changed during the implementation

**Created**
- `app/src/main/java/com/example/expensetracker/data/Mood.kt`
- `app/src/main/java/com/example/expensetracker/data/Memory.kt`
- `app/src/main/java/com/example/expensetracker/data/MemoryStore.kt`
- `app/src/main/java/com/example/expensetracker/data/UserPreferences.kt`
- `app/src/main/java/com/example/expensetracker/ui/diary/DiaryListScreen.kt`
- `app/src/main/java/com/example/expensetracker/ui/diary/DiaryListViewModel.kt`
- `app/src/main/java/com/example/expensetracker/ui/diary/MemoryFormScreen.kt`
- `app/src/main/res/drawable/ic_delete.xml`
- `app/src/main/res/drawable/ic_notebook.xml`
- `app/src/main/res/drawable/ic_star_filled.xml`
- `app/src/main/res/drawable/ic_star_outline.xml`

**Modified**
- `app/src/main/java/com/example/expensetracker/MainActivity.kt`
- `app/src/main/java/com/example/expensetracker/ui/theme/Theme.kt`
- `app/src/main/res/values/strings.xml`

**Removed as obsolete**
- `app/src/main/java/com/example/expensetracker/data/Expense.kt`
- `app/src/main/java/com/example/expensetracker/ui/expenses/ExpenseListScreen.kt`
- `app/src/main/java/com/example/expensetracker/ui/expenses/ExpenseListViewModel.kt`

The final two corrections changed `DiaryListScreen.kt` and added `ic_star_outline.xml` only.

## Commands executed and evidence

Final build command (run from the project root in the Windows/Android Studio environment):

```bash
cd "C:/Users/Sajedeh/AndroidStudioProjects/DiaryWorkshop" && export JAVA_HOME="/c/Program Files/Android/Android Studio/jbr" && ./gradlew.bat :app:assembleDebug 2>&1 | grep -E "^w:|^e:|BUILD|FAIL" | head -20
```

Recorded result:

```text
BUILD SUCCESSFUL in 11s
```

The final report records `:app:compileDebugKotlin` and `:app:assembleDebug` as successful, with no compilation errors or warnings. The APK was regenerated at `app/build/outputs/apk/debug/app-debug.apk`.

This is build evidence only. No unit-test or instrumentation-test run is claimed. The user confirms that the screenshots and demo video are complete; exact individual gesture-boundary test results are not separately recorded here.

## Comparison summary

| Criterion | Reference behavior | Our implementation | Status |
|---|---|---|---|
| Create form and validation | Save disabled unless title and body are entered | Both fields required; whitespace-only content is rejected as an implementation decision | Implemented; whitespace rule is a design decision |
| Mood and marked state | Three moods; marked switch | Three moods, default neutral, marked switch | Implemented |
| Local persistence | Saved memories survive app restart | SharedPreferences + JSON; load on startup | Implemented; persistence was device-tested in the session record |
| Editing | Tapping a card opens edit mode; edit-save reference details unknown | Prefilled edit; update by original ID and preserve creation time | Implemented; this behavior is an implementation decision beyond the observed reference |
| Search and mood filter | Student reports both work | Title/body search and mood filter can be combined | Implemented |
| Swipe delete | Red action and delete in either direction; exact threshold unknown | Finger-tracked both directions; strict greater-than-50% threshold; persistent delete | Implemented and build-verified; final device gesture check remains important |
| Marked/unmarked card footer | Marked indicator observed; unmarked footer not fully specified | Marked: filled yellow star + نشان‌دار; unmarked: hollow star + عادی | Implemented in final correction |

## Targeted fix record

### Fix 1 — Reversed swipe direction

- **Observed difference:** the card moved opposite to the finger in RTL.
- **Cause:** `Modifier.offset { }` is layout-direction-aware and mirrored the raw horizontal drag offset in RTL.
- **Change:** use `Modifier.absoluteOffset { IntOffset(dragOffset.roundToInt(), 0) }`.
- **Preserved behavior:** both swipe directions, the strict measured-width threshold, animation, and persistent deletion logic.
- **Verification:** final Gradle build succeeded in 11 seconds. Physical gesture verification belongs to the completed device demo; exact 49%/50%/51% results are not separately logged.

### Fix 2 — Marked/unmarked star display

- **Change:** marked memories display a filled yellow star and `نشان‌دار`; unmarked memories display a hollow star and `عادی`.
- **Files:** `DiaryListScreen.kt`; new `res/drawable/ic_star_outline.xml`.
- **Verification:** final Gradle build succeeded in 11 seconds.

## Git status

The user confirms that one Git commit has already been created. The exact commit hash and commit message were not supplied in the available record, so they are intentionally not invented. After copying these updated documentation files into the project, record the documentation update in a new commit rather than rewriting the existing commit.

## Tokens / cost

Not recorded by the available tool/session logs.
