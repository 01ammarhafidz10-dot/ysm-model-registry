# Developer Operational Rules & Protocols

## [Human Gatekeeping]
* **Never Accept Blind Changes:** Review every single code diff (visual comparison of file changes) line-by-line in your workspace view before authorizing a disk write. Prevent "vibe-coding" amnesia.
* **Enforce Atomic Tasks:** Command the agent to complete exactly one file modification or local milestone before allowing it to proceed to the next step.
* **Halt on Failure:** If the agent fails to fix a specific bug after two attempts, clear the active session completely and rewrite your prompt constraints.

## [Verification & Rollback Protocols]
* **Independent Verification (Trust, But Compile):** Immediately run your local build or compilation commands (`./gradlew compileJava` for your NeoForge project) in your terminal the moment the agent finishes a task to catch silent bugs early. Never let the agent be the sole judge of its own success.
* **Three-Strike Rollback:** If the agent fails to resolve a compilation error or bug after two or three attempts, do not let it keep guessing. Use Git to roll back its changes (`git restore src/`), refine your SKILL.md or prompt constraints, and try again from a clean state.

## [Workflow Trigger Protocols]
* **Drive with Slash Commands:** Leverage the /newcontent, /shipit, and /discuss shortcuts for routine development tasks rather than manually typing multi-stage layout prompts. This prevents agent drift and keeps subagents bound to our structured pipeline.
* **Review the Automated Artifacts:** Before approving a disk write or code change during a workflow execution, critically inspect the agent-generated Task Lists and Implementation Plans inside the Antigravity review window to confirm strict execution boundaries.
* **Audit the Automated Logs:** When using scripted automated testing pipelines, allow the agent to pull down terminal snippets for quick review, but independently verify your local logs/debug.log file to catch silent mod registry warnings or FML setup exceptions early.
