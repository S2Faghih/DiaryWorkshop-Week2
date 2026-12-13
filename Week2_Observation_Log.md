# Observation Log — Diary

**Reference observation date:** 2026-12-10  
**Method:** Manual interaction by the student; no APK inspection or reverse engineering.

## Reference app — observed behavior

- The home screen shows `دفتر خاطرات`, the subtitle `خاطره‌های روزانه`, a plus action, a memory count, and an empty-state message.
- The new-memory form contains `عنوان`, `متن خاطره`, the moods `شاد` / `معمولی` / `ناراحت`, and a `نشان‌دار` switch.
- In the supplied form screenshots, neutral (`معمولی`) is initially selected and marked is off.
- The student tested both fields empty, title-only, and body-only; Save remained disabled in all three cases.
- A valid memory can be saved; the app returns to the home screen and displays the new card.
- The card shows title, body, date/time, mood emoji and label. A marked memory displays a star/marked indication.
- Saved data remains after closing and reopening the app.
- Tapping a saved card opens edit mode. The reference edit-save result was not separately documented.
- The student reports that partial-text search and mood filtering work.
- The student reports that the light/dark theme switch works.
- The student reports that swiping either direction invokes the red delete action and deletes the memory. The exact reference threshold was not measured.
- A size control is visible. Exact values and persistence behavior were not established by the original observation.

## Unknown reference behavior

- Whitespace-only title/body validation.
- Maximum input lengths and duplicate-title behavior.
- Exact edit-save result and timestamp behavior.
- Exact list ordering rule.
- Exact swipe threshold, velocity handling, confirmation, and undo behavior.
- Exact theme/size persistence after restart.

## Our implementation — kept separate from reference observations

- The app stores memories locally with SharedPreferences + JSON and restores them on startup.
- The app requires both title and body to contain non-whitespace text; saved text is trimmed.
- Editing updates the same memory ID and preserves the original creation timestamp.
- Search matches title or body; the mood filter can be combined with search.
- Theme and size preferences are stored locally.
- Swipe deletion uses the measured card width and deletes only when the absolute drag distance is strictly greater than half the card width. Exactly 50% or less returns the card. Deletion is persistent and has no undo.
- The final direction correction uses `absoluteOffset`, preventing RTL layout mirroring from reversing the card's physical movement.
- Marked cards show a filled yellow star and `نشان‌دار`; unmarked cards show a hollow star and `عادی`.
- The empty state uses a notebook icon in a teal rounded square. Form top/bottom actions remain fixed while the central content scrolls.

## Evidence status

- The screenshots stored in the project's `evidence/` directory are screenshots of the original reference diary application. They were used as reference material for observation, not as screenshots of this implementation.
- The implementation screenshots and demo video were prepared separately from the `DiaryWorkshop` project folder; they are not stored in `evidence/`.
- The final recorded Gradle build succeeded; see `evidence/build-result.txt`.
- A successful build does not independently verify touch gestures, exact swipe percentages, keyboard insets, or visual fidelity. The separate device demo is the evidence for runtime behavior; no individual 49%/50%/51% test result is asserted in this log.
