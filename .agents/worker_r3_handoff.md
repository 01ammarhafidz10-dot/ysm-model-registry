# Agent Config, Skills, and Tools Audit Report (R3)

## 1. Observation

### 1.1 Directory & File Audit of `.agents/` and `.gemini/`
* **`.gemini/settings.json`**:
  * Contains the setting `"general.plan.directory": ".gemini/plans"`.
* **`.gemini/policies/plans-policy.json`**:
  * Grants read/write permissions for `.gemini/plans/*` directories and targets.
* **`.agents/agents.md`**:
  * Only contains section `## 4. Advanced Automation & Tool Selection Protocols` (starting from line 1). The preceding sections (1, 2, 3) are completely absent.
  * Line 2 states: `* Context-Driven Selection: Do not load skills globally. Dynamically activate specialized skills (like mixin-scaffolding) only when the immediate prompt scope requires it...`
  * Line 3 details the slash commands `/newcontent` and `/shipit` matching workflow JSON layouts.
  * Line 4 requires executing the `search_parchment_mappings` function tool before writing/modifying Java bytecode or Mixin targets.
  * **Observation**: The skill `mixin-scaffolding` mentioned on Line 2 is completely missing from the `.agents/skills/` directory and is not registered in the system prompt's available skills.

---

### 1.2 Local Skills & Companion Scripts Audit
We audited the 6 local skills located in `.agents/skills/`:

1. **`audio-manifest-builder`**:
   * **`SKILL.md`**: Present. Execution protocol on Line 6 states: `Trigger asset reconciliation loops by executing the companion file: python3 sound_builder.py`.
   * **Companion Script (`sound_builder.py`)**: Present at `.agents/skills/audio-manifest-builder/sound_builder.py` but **not** in the workspace root directory.
   * **Path Mismatch**: Running `python3 sound_builder.py` from the root directory will fail because the script is not at the root. Furthermore, `sound_builder.py` relies on relative paths like `src/main/resources/assets/examplemod/sounds` which are only valid when the current working directory is the workspace root. Thus, running it from inside `.agents/skills/audio-manifest-builder/` will fail because the `src` folder is not found there. To execute it correctly from the workspace root, the execution protocol path needs to be updated to: `python3 .agents/skills/audio-manifest-builder/sound_builder.py`.

2. **`git-safe-compiler`**:
   * **`SKILL.md`**: Present. Execution protocol on Line 6 states: `Instead of typing long terminal commands, invoke the local script file path directly: ./compiler.sh`.
   * **Companion Script (`compiler.sh`)**: Present at `.agents/skills/git-safe-compiler/compiler.sh` but **not** in the workspace root directory.
   * **Path Mismatch**: Running `./compiler.sh` from the workspace root will fail because the script is not present at the root. The script itself is designed to run with the workspace root as the working directory (it references `./gradlew` and `git` commands). To execute it correctly from the workspace root, the execution protocol path needs to be updated to: `.agents/skills/git-safe-compiler/compiler.sh`.

3. **`gradle-management`**:
   * **`SKILL.md`**: Present. No companion scripts listed. It relies on the local project directory wrapper `./gradlew` and a local portable JDK path (`JAVA_HOME=./.jdk/jdk-21.0.11+10`). Both the gradle wrapper (`gradlew`) and the `.jdk` folder (`.jdk/jdk-21.0.11+10`) are present and valid.

4. **`localization-handler`**:
   * **`SKILL.md`**: Present. No companion scripts listed.

5. **`quickplay-runner`**:
   * **`SKILL.md`**: Present. No companion scripts listed.

6. **`tag-management`**:
   * **`SKILL.md`**: Present. No companion scripts listed.

---

### 1.3 Custom Tools Audit
We audited `.agents/tools/tool_schemas.json` and `.agents/tools/tool_handlers.py`:

1. **`search_parchment_mappings`**:
   * **Schema**: Requests `class_name` (required, string) and `method_keyword` (optional, string).
   * **Python Handler**: Defined as `def search_parchment_mappings(class_name, method_keyword=None)`.
   * **Match**: The argument signatures, names, and parameter types match exactly.
   * **Behavior**: Returns a JSON string of mock parchment mappings.

2. **`fetch_modrinth_dependency`**:
   * **Schema**: Requests `mod_id` (required, string).
   * **Python Handler**: Defined as `def fetch_modrinth_dependency(mod_id)`.
   * **Match**: The argument signatures, names, and parameter types match exactly.
   * **Functionality Conflict**: The python handler performs a real external HTTP/HTTPS request to the Modrinth web API (`https://api.modrinth.com/v2/project/{mod_id}`) using `urllib.request.urlopen`. Since the agent operates in `CODE_ONLY` network mode, external HTTP/HTTPS connections are blocked. The execution of this tool handler in this environment will always fail with a socket or connection error.

---

### 1.4 Workflow Pipelines Audit
We audited `.agents/workflows/newcontent.json` and `.agents/workflows/shipit.json`:

1. **`newcontent.json`**:
   * **Pipeline**:
     * Step 1: Agent: `Feature-Developer`, Skill: `content-registration`
     * Step 2: Agent: `Data-Generator`, Skill: `datagen-orchestration`
     * Step 3: Agent: `Asset-Linter`, Skill: `localization-handler`
   * **Trace Check**:
     * Skill `content-registration` is **missing** (does not exist in `.agents/skills/` or system available skills).
     * Skill `datagen-orchestration` is **missing** (does not exist in `.agents/skills/` or system available skills).
     * Skill `localization-handler` is present at `.agents/skills/localization-handler`.
   * **Result**: The workflow cannot be executed in its entirety because two out of three pipeline steps depend on non-existent skills.

2. **`shipit.json`**:
   * **Pipeline**:
     * Step 1: Agent: `QA-Compiler`, Skill: `git-safe-compiler`
     * Step 2: Agent: `Runtime-Tester`, Skill: `quickplay-runner`
   * **Trace Check**:
     * Skill `git-safe-compiler` is present at `.agents/skills/git-safe-compiler`.
     * Skill `quickplay-runner` is present at `.agents/skills/quickplay-runner`.
   * **Result**: The workflow traces successfully.

---

## 2. Logic Chain

1. **`agents.md` Structure**:
   * The file starts directly with section `## 4.`, indicating that sections 1 to 3 were truncated or omitted during configuration setup.
   * The text references a `mixin-scaffolding` skill, but we checked the filesystem and no such folder exists in `.agents/skills/`. Therefore, this protocol references a missing skill.
2. **Companion Script Path Mismatches**:
   * In `audio-manifest-builder` and `git-safe-compiler`, the protocols refer to scripts as `python3 sound_builder.py` and `./compiler.sh`.
   * Since these scripts are located in their respective skill subdirectories (`.agents/skills/audio-manifest-builder/` and `.agents/skills/git-safe-compiler/`) and not at the root, invoking them using those relative paths from the root directory will fail.
   * Running `sound_builder.py` inside its subdirectory also fails because the relative path `src/main/resources/...` it attempts to modify does not exist inside `.agents/skills/audio-manifest-builder/`.
   * Thus, both scripts must be invoked from the workspace root using their relative paths: `python3 .agents/skills/audio-manifest-builder/sound_builder.py` and `.agents/skills/git-safe-compiler/compiler.sh`.
3. **Tool Handler Restrictions**:
   * Comparing `tool_schemas.json` and `tool_handlers.py` shows complete signature parity.
   * However, `fetch_modrinth_dependency` performs a network fetch to `https://api.modrinth.com`. Because the agent workspace is in `CODE_ONLY` network isolation mode, this request cannot succeed, leading to runtime failures if used.
4. **Workflow Parity**:
   * By checking the list of folders in `.agents/skills/` against the `skill` fields in `newcontent.json`, we find that `content-registration` and `datagen-orchestration` are missing, which breaks the `/newcontent` slash command pipeline execution.
   * We verified `shipit.json` works correctly as both `git-safe-compiler` and `quickplay-runner` skills exist.

---

## 3. Caveats

* **Network Isolation**: The behavior of `fetch_modrinth_dependency` was audited statically and is concluded to fail due to `CODE_ONLY` mode network restrictions. No real external request was bypassed to check other Modrinth API variations.
* **Game/Runtime Behavior**: No game integration was launched during this audit. The QuickPlay parameters were audited statically based on configuration files and the `quickplay-runner` schema.

---

## 4. Conclusion

* **Audit Status**: **WARNING / MISCONFIGURED**.
* **Key Deficiencies**:
  1. **Truncated Config**: `.agents/agents.md` is truncated, missing sections 1-3, and references a missing `mixin-scaffolding` skill.
  2. **Path Mismatches in Protocols**: `audio-manifest-builder` and `git-safe-compiler` protocols reference `python3 sound_builder.py` and `./compiler.sh` which fail if executed as documented from the workspace root.
  3. **Network Isolation Conflict**: `fetch_modrinth_dependency` uses external web calls which will fail under the agent's `CODE_ONLY` network constraint.
  4. **Unregistered Pipeline Skills**: The `/newcontent` workflow references `content-registration` and `datagen-orchestration` skills that are not present in the workspace.

---

## 5. Verification Method

To verify these findings:
1. Try running `./compiler.sh` from the workspace root:
   ```bash
   ./compiler.sh
   ```
   (Should return "No such file or directory")
2. Verify the correct path execution:
   ```bash
   .agents/skills/git-safe-compiler/compiler.sh
   ```
   (Will start compile checks successfully, then clean up)
3. Check the existence of the missing skills referenced in the workflows:
   ```bash
   ls .agents/skills/content-registration
   ls .agents/skills/datagen-orchestration
   ls .agents/skills/mixin-scaffolding
   ```
   (All should return "No such file or directory")
4. Inspect the code of `tool_handlers.py` to confirm the external API call in `fetch_modrinth_dependency`:
   ```bash
   grep -n "api.modrinth.com" .agents/tools/tool_handlers.py
   ```
   (Line 19: `url = f"https://api.modrinth.com/v2/project/{mod_id}"` should match)
