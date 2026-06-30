# Original User Request

## Initial Request — 2026-06-29T02:11:49Z

Verify the integrity, compilation, and completeness of the `minecraft-modding-revamped` workspace following a recent manual migration of development files. This includes checking for incomplete files, Gradle builds, agent scripts, API configurations, custom tools, local skills, and mod assets (language files, sound maps, tags).

Working directory: /home/ammar/minecraft-modding-revamped
Integrity mode: development

## Requirements

### R1. Java and Gradle Compilation Audit
Verify that the Gradle build setup, dependencies, and Java source files compile without errors. Run compilation checks and identify any missing dependencies or syntax issues.

### R2. Asset & Resource Integrity Verification
Scan the project's resources (textures, models, blockstates, `sounds.json`, lang files, and tag JSONs) to find missing files, orphaned registrations, broken JSON syntax, or unmapped/missing localization keys.

### R3. Agent Config, Skills, and Tools Audit
Verify that the agent files, including `.agents/agents.md`, local skills (`SKILL.md` files), custom tool schemas, and scripting hooks (such as tool handlers or workflow JSONs) are complete, valid, and trace correctly to their corresponding scripts.

## Acceptance Criteria

### Audit Reporting
- [ ] The final output must detail the compilation status (success/failure) of the project and list any compile warnings/errors.
- [ ] The final output must list any missing, empty, or structurally incomplete mod assets or localization keys.
- [ ] The final output must list any missing or invalid agent files, schemas, scripts, or skills in the `.agents/` or `.gemini/` directories.
- [ ] The final output must present a consolidated list of recommended actions/fixes to resolve the identified discrepancies.
