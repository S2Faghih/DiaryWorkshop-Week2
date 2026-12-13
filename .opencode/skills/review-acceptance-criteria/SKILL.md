---
name: review-acceptance-criteria
description: Use when a requirement is vague and needs to be converted into observable, testable acceptance criteria before implementation.
---

## Input
One vague requirement and the user flow it describes.

## Steps
1. Identify words that cannot be checked directly on screen or through a repeatable action.
2. Rewrite the requirement as Given / When / Then. Include the starting state, user action or input, and observable result.
3. Record anything the requirement does not decide as an open question. Do not guess or silently turn an assumption into a requirement.

## Output
- One testable Given / When / Then acceptance criterion.
- At least one open question, or `None identified` if the requirement is fully specified.
- Any assumptions clearly separated from observed behavior.
