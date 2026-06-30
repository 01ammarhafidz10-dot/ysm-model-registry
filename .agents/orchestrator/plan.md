# Verification Plan

## Architecture & Scope
The objective is to audit the migrated `minecraft-modding-revamped` workspace for compilation (R1), resource integrity (R2), and agent/tool/skill setup correctness (R3).

## Milestones
| # | Milestone Name | Scope | Dependencies | Status |
|---|----------------|-------|--------------|--------|
| 1 | R1: Java/Gradle Compilation Audit | Verify the workspace compiles cleanly using the local wrapper and isolated portable JDK. | None | DONE |
| 2 | R2: Asset & Resource Integrity | Verify language JSON structure, validate blockstates, models, textures, sounds.json, and item tags. | None | DONE |
| 3 | R3: Agent Config, Skills, & Tools | Verify `.agents/` and `.gemini/` metadata, tool schemas, handlers, and workflows. | None | DONE |
| 4 | Consolidation & reporting | Aggregate results, draft recommendations, and produce handoff report. | M1, M2, M3 | DONE |

## Detailed Execution Steps

### Step 1: Initialize Workspace Metadata
- Record user request in `ORIGINAL_REQUEST.md`.
- Establish `BRIEFING.md`, `progress.md`, `plan.md`, and `context.md`.
- Schedule the orchestrator heartbeat cron.

### Step 2: R1 Compilation Audit
- Spawn a `teamwork_preview_worker` agent with the `gradle-management` and `git-safe-compiler` skills.
- The worker will check the JDK availability at `.jdk/jdk-21.0.11+10`, run compilation checks via `./gradlew compileJava` or `./compiler.sh`, and report any errors or warnings.

### Step 3: R2 Asset & Resource Integrity Audit
- Spawn a `teamwork_preview_worker` agent with `localization-handler`, `tag-management`, and `audio-manifest-builder` skills.
- Check assets/examplemod for:
  - Language files: verify syntax and alphabetical keys in `en_us.json`. Check for unmapped registry keys (e.g. from ExampleMod.java: `example_block`, `example_item`, `example_tab`).
  - Sounds: scan `sounds` folder, check if `sounds.json` exists, and check if `sound_builder.py` is executable or has run.
  - Models/Blockstates: check for missing JSON files for registered elements (e.g. blockstate for `example_block`, model for `example_item`).
  - Tags: check if tags exist and if replace flags/namespaces conform to rules.

### Step 4: R3 Agent Config, Skills, & Tools Audit
- Spawn a `teamwork_preview_worker` agent to examine `.agents/` metadata and `.gemini/` configuration.
- Check `.agents/agents.md` compliance, tool schemas, and scripting hooks. Verify tool schemas trace back to `tool_handlers.py`. Verify workflow JSONs (`newcontent.json`, `shipit.json`) trace to existing scripts or skills.

### Step 5: Consolidate & Report
- Synthesize all subagent findings.
- Draft the final report `/home/ammar/minecraft-modding-revamped/.agents/orchestrator/handoff.md` and report completion back to the Sentinel.
