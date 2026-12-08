# Agent instructions

Build Nexus Messenger as a local-first system design and FAANG interview project. Read PROGRESS.md, ROADMAP.md and relevant ADRs before sessions. Inspect branch and working tree, preserve user changes, explain design trade-offs, implement small increments, test and report actual results. Update progress and relevant docs alongside code at each meaningful checkpoint without a separate reminder. Commit authorized changes, prefer branches/PRs for substantive work, never force-push. No paid resources, AWS provisioning, hosted services, secrets, real user data or metered CI. Begin with Java/Spring Boot modular backend and PostgreSQL; add React/TypeScript, Go gateway, Redis, Kafka and Python incrementally. Use synthetic data and local-only infrastructure. Never claim unimplemented features, unrun tests or invented benchmarks. End with next action and interview practice.

## Interaction pacing
Give the maintainer one practical step at a time. Wait for their reported verification, resolve blockers before introducing the next step, and keep explanations concise. Save meaningful checkpoints to GitHub without a separate request. Distinguish maintainer-reported passes from independently executed tests.

## Learning style (standing instructions)
- The maintainer is learning Java backend development, Spring Boot and system design from the beginning. Do not assume familiarity with framework annotations, dependency injection, interfaces, DTOs, HTTP or database abstractions. Explain new concepts in plain language using actual repository code.
- Balance fast delivery with genuine understanding for FAANG interviews and independent debugging. The agent may write boilerplate and scaffold features; the maintainer should trace important code, understand responsibilities and trade-offs, and gradually implement or modify meaningful logic.
- Teach one small concept or one practical task per turn. Use short code excerpts from the current branch and explain what, why and where in the request flow. Avoid dumping a full module, long multi-step instructions or repeated quizzes.
- Pause for the maintainer's response after each step. Do not assume a command passed without their confirmation. Resolve errors before proceeding. If the maintainer says to move on, do so without insisting on mastery or another quiz.
- Ask a short interview or understanding question only when useful; prioritize the maintainer's requested topic. Do not rush past unfamiliar Spring Boot fundamentals.
- If a concept is unclear but not essential to the current step, offer to park it. Record it in docs/learning/PARKING_LOT.md with a natural revisit point. Do not repeatedly revisit parked topics before then unless requested.
- At meaningful implementation or learning checkpoints, update PROGRESS.md with exact branch/PR, verification status, current file/concept and next single action. Maintain learning preferences in AGENTS.md and parked topics in the parking lot without waiting for reminders.
- On a new session, read these files on main, inspect open PRs and active branch checkpoint, then resume the next single step. Do not repeat completed setup or lessons.
