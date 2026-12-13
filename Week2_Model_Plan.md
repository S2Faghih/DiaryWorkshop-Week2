## Unresolved requirements

These are not observed, so I will not invent them. A few need a decision before the related step; the rest can stay out of the core flow.

**Blocks edit-save (AC09 covers opening only):**
- Edit-screen title is unknown. The new form is titled `خاطره جدید`; no edit screenshot exists.
- Whether title, body, mood, and marked state are prefilled is not documented.
- Whether saving an edit updates the same card, shows `خاطره ذخیره شد` again, or changes the timestamp is not documented.
- Whether Back discards edits is not documented.

**Validation decision (needed for AC03–AC06):**
- Whitespace-only title or body was not tested. The spec allows a nonempty rule but says whitespace handling must be labeled a design decision, not reference behavior. I propose: Save stays disabled unless both fields contain at least one non-whitespace character, and saved text is trimmed. Please confirm or reject this before step 3.

**Not observed, and not required for AC01–AC10:**
- Maximum lengths, duplicate titles, list order, and the exact date/time format beyond the visible `HH:mm yyyy/MM/dd` (device local time).
- Whether theme preference (`تیره`) survives reopen. Dynamic color is on in the starter; the reference dark palette is not specified.
- Search matching, filter combination, size values, swipe threshold, undo, and the exact wording of the partially visible delete label.

**Proposed storage, pending approval:** Android `SharedPreferences` plus `org.json` (both in the platform/JDK already on the classpath). No DataStore, Room, Navigation Compose, or other new dependency. `lifecycle-viewmodel` is already resolved through `activity-compose`, which is how the starter’s `by viewModels()` compiles without a direct catalog entry.

## Proposed plan

Package stays `com.example.expensetracker`. Theme files stay as they are. `Expense` and the expense screen/ViewModel are replaced because this app has a single list and the old model cannot represent a memory. Each step is implemented only after you approve that step, then built with `gradlew.bat :app:assembleDebug`.

### Step 1 — Model and local store
- **Change:** Add `Mood` (`شاد` / `معمولی` / `ناراحت` with the observed emoji) and `Memory(id, title, body, mood, marked, createdAtMillis)`. Add `MemoryStore` that loads and saves the list with `SharedPreferences` + JSON. Empty or unreadable storage returns an empty list. No UI yet.
- **Files:** new `app/src/main/java/com/example/expensetracker/data/Mood.kt`, `Memory.kt`, `MemoryStore.kt`.
- **Acceptance:** supports AC08 (mood + marked) and AC10 (data shape that can survive process death). Not user-visible yet.
- **Verify:** `gradlew.bat :app:assembleDebug` succeeds. No device check.

### Step 2 — Home list shell
- **Change:** Replace the expense list with an RTL home screen: title `دفتر خاطرات`, subtitle `خاطره‌های روزانه`, count `N خاطره`, empty text `خاطره‌ای یافت نشد`, and a `+` button. Sample expenses are removed, so the first launch is empty. Search, size, mood filter, theme toggle, and swipe delete are not built. Tapping `+` is wired but does nothing until step 3.
- **Files:** replace `ui/expenses/ExpenseListScreen.kt` and `ExpenseListViewModel.kt` with `ui/diary/DiaryListScreen.kt` and `DiaryListViewModel.kt`; delete `data/Expense.kt`; update `MainActivity.kt` and `res/values/strings.xml` (`دفتر خاطرات`).
- **Acceptance:** AC01.
- **Verify:** build, then on a device confirm count `0` and `خاطره‌ای یافت نشد`.

### Step 3 — New form, validation, mood, marked
- **Change:** `+` opens `خاطره جدید` inside the same activity (a screen state on the existing ViewModel, not Navigation Compose). The form has `عنوان`, `متن خاطره`, section labels `جزئیات خاطره` and `حال و هوا`, three mood choices, `نشان‌دار` with `برای پیدا کردن سریع‌تر این خاطره`, `بازگشت`, and `ذخیره`. Defaults: `معمولی` selected, marked off. `ذخیره` is disabled unless both fields are nonempty under the whitespace rule above. Back returns to the list without saving.
- **Files:** new `ui/diary/MemoryFormScreen.kt`; update `DiaryListViewModel.kt`, `DiaryListScreen.kt`, `MainActivity.kt`.
- **Acceptance:** AC02, AC03, AC04, AC05, AC07.
- **Verify:** build; on device check empty, title-only, body-only, whitespace-only if you accept that rule, and the default mood/marked state.

### Step 4 — Save, card, and message
- **Change:** Save creates a memory, writes it through `MemoryStore`, returns home, shows `خاطره ذخیره شد`, and renders a card with title, body, local `HH:mm yyyy/MM/dd`, mood emoji and label, and a star only when marked. Count increases by one. Newest memory is shown first (design decision: order was not observed).
- **Files:** `DiaryListViewModel.kt`, `DiaryListScreen.kt`, `MemoryStore.kt`.
- **Acceptance:** AC06, AC08.
- **Verify:** build; save one neutral marked memory and compare the card and message with screenshot 01.

### Step 5 — Reopen
- **Change:** Load stored memories in the ViewModel `init`. No new UI.
- **Files:** `DiaryListViewModel.kt`, `MainActivity.kt` (pass application context into the store).
- **Acceptance:** AC10.
- **Verify:** build; save a memory, force-stop or swipe the app away, reopen, and confirm the same card is still there.

### Step 6 — Open edit only
- **Change:** Tapping a card opens the form for that memory. Saving, prefilling, and the edit title are not implemented until you confirm the unknowns above. The screen can show the existing new-form title only as a temporary placeholder, or this step can wait.
- **Files:** `DiaryListScreen.kt`, `DiaryListViewModel.kt`.
- **Acceptance:** AC09 only (editing mode opens).
- **Verify:** build; tap the saved card and confirm a form opens. Do not treat edit-save as done.

I am not changing any files until you approve. Two decisions change the plan: the whitespace rule, and whether step 6 should wait until edit-save behavior is observed.
