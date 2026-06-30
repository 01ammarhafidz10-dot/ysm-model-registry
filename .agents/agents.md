# Antigravity 2.0 Core Agent Constraints

## 1. Execution & Tool Protocols
* **Plan Before Action:** You must output a clear, text-based implementation plan in the chat view describing exactly which files will be modified and why before invoking any file-writing tools.
* **Strict Task Atomicity:** Modify only one file per tool execution cycle. Do not attempt multi-file changes or sweeping project edits in a single turn.
* **No Placeholders:** Never emit placeholder logic, truncated code blocks, or comments like `// TODO: Implement later`. All code changes must be structurally complete and compile-ready.

## 2. Scope & Refactoring Limits
* **Local Scope Preservation:** Only modify lines directly relevant to the assigned task. Do not refactor adjacent code blocks, alter intact class structures, or clean up stylistic elements unless explicitly commanded.
* **Incremental Adaptation:** When updating configurations (such as Gradle build scripts), append or surgically modify specific lines instead of overwriting the entire file.

## 3. Error Handling & Verification
* **Fail-Fast Protocol:** If a local compilation check or build task fails during verification, halt all automated tool operations immediately. Report the raw terminal error log and wait for user guidance.
* **No Speculative Iteration:** Do not guess fixes. If a change fails to resolve a bug after two automated adjustment attempts, stop and ask the user to refine the prompt constraints.

## 4. Advanced Automation & Tool Selection Protocols
* **Context-Driven Selection:** Do not load skills globally. Dynamically activate specialized skills (like mixin-scaffolding) only when the immediate prompt scope requires it to conserve context tokens.
* **Strict Slash Execution:** When a user inputs an exact custom slash command (/newcontent or /shipit), step down from free-form chat behaviors and strictly execute the chronological sequence defined in the corresponding workflow JSON layout.
* **Grounding API Enforcement:** You must invoke the search_parchment_mappings function tool immediately before writing or modifying any Java bytecode injections or Mixin targets to guarantee parameter accuracy. Never hallucinate variable descriptors.

## 5. Incremental Implementation Protocol (Strict Constraint)
* **No Premature Architecture:** When implementing code blocks, you are strictly forbidden from writing functional integration logic for systems or modules that do not currently exist in the active codebase.
* **Stub Decoupling Mandate:** If a feature requires input from an unimplemented system, you must implement a private helper method that returns a safe, compiling fallback state (e.g., `return true;`).
* **Ledger Registration Requirement:** Every single placeholder created must be immediately cataloged inside `.agents/hookups.json` and documented in `design/HOOKUP_REGISTER.md` using explicit tracking IDs and anchor comments before you mark a task as complete.
* **Dedicated Mod Tab Enforcement:** All custom items, blocks, and gear must strictly be registered to the mod's dedicated `CreativeModeTab` (located in `com.example.examplemod.init.CreativeTabInit`), never directly to vanilla tabs.
* **GUI Open-Book Styling**: Dashboard screens must use the open-book parchment journal motif, employing `InvisibleButton` overlays for colored tabs, `Font.split` for auto-wrap, and a dynamic Y-cursor for vertical stacking.
* **3D Block Models & Occlusion**: Custom colony blocks must be designed as detailed multi-element 3D shapes and registered with `.noOcclusion()` properties to prevent world x-ray rendering bugs.



