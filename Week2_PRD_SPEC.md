# Diary — PRD and Functional Specification
Date: 2026-12-10 | Reference: Diary (دفتر خاطرات) | Method: manual black-box observation only.

## Goal and scope
Enable a Persian-speaking user to create, view and edit a daily memory and retrieve saved memories after reopening the app. Core flow: list → new memory → validation → save → list → edit → reopen. Mood and marked state are included in the creation flow. Search, mood filtering, swipe deletion, theme switching and size controls are documented but deferred unless the core flow is complete. No reverse engineering.

## Context and constraints
Use the working Kotlin/Jetpack Compose starter, existing architecture and theme infrastructure. Use RTL Persian labels. No new dependencies without approval. Only modify app/src/main after a plan is approved. Run the Gradle wrapper after each code change and review the diff. Keep the reference APK outside the workspace. Do not access credentials or local.properties. Choose a local storage approach using existing APIs, subject to plan approval; the reference implementation is unknown.

## Observed behavior
- Home title دفتر خاطرات, subtitle خاطره‌های روزانه, plus button, count and empty state خاطره‌ای یافت نشد. Dark theme shown in screenshots; user confirms switching light/dark works.
- New form خاطره جدید contains عنوان, متن خاطره, three moods شاد / معمولی / ناراحت, and نشان‌دار switch. Neutral is initially selected and marked is off in the screenshots.
- Save is disabled when both inputs are empty, when only title is empty, and when only body is empty. Valid title and body allow saving; saving returns to the home screen, shows خاطره ذخیره شد, and displays the new card.
- Card includes title, body, date/time, mood emoji and label; marked card has a star. Count increases from zero to one in the supplied example.
- User confirms tapping a saved card opens editing mode. Actual edit-save outcome has not been separately documented.
- Saved data remains after closing and reopening the app.
- User confirms typing part of a search term filters the list and mood filtering works. Search hint indicates title or body; separate matching rules not verified.
- User confirms swiping left or right deletes without confirmation; screenshot shows red delete action during swipe. Exact threshold and undo behavior unknown.
- Size control displays اندازه: متوسط; available values and behavior unknown.

## Acceptance criteria — core flow
| ID | Given | When | Then |
|---|---|---|---|
| AC01 | Home has zero memories | Home is displayed | Count is zero and empty-state message appears |
| AC02 | Home screen | Tap + | New memory form opens with title, body, mood options and marked switch |
| AC03 | New form | Both fields are empty | Save is disabled |
| AC04 | New form | Enter body only | Save is disabled |
| AC05 | New form | Enter title only | Save is disabled |
| AC06 | New form with nonempty title and body | Tap Save | Return to home; new card appears with entered text; count increases by one; saved message appears |
| AC07 | New form with default selections | Inspect the controls | Neutral mood is selected and marked is off |
| AC08 | Valid form with neutral mood and marked on | Save | Card shows neutral label/emoji and star |
| AC09 | Saved card on home | Tap card | Editing mode opens |
| AC10 | A saved memory exists | Close and reopen app | Saved memory remains in list |

## Unknowns / decisions requiring clarification
- Edit-save behavior, prefilled fields and whether edited timestamp changes: verify before implementing edit saving; opening edit is confirmed.
- Whitespace-only fields, maximum lengths, duplicate titles, ordering, exact date/time generation, and persistence of theme preference are unknown.
- Separate title/body matching, filter combination/reset, size options, swipe threshold and undo remain unknown.
- Implementation may use a reasonable nonempty-field rule; whitespace handling must be identified as a design decision rather than observed reference behavior.

## Expected output
One working core flow, approved stepwise plan, changed files and diff, real Gradle output, device checks against criteria, comparison and one targeted fix or documented obstacle. No claim of matching behavior until tested.
