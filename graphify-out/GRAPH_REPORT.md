# Graph Report - .  (2026-06-29)

## Corpus Check
- Corpus is ~15,734 words - fits in a single context window. You may not need a graph.

## Summary
- 134 nodes · 140 edges · 24 communities (14 shown, 10 thin omitted)
- Extraction: 85% EXTRACTED · 15% INFERRED · 0% AMBIGUOUS · INFERRED: 21 edges (avg confidence: 0.91)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- [[_COMMUNITY_Workspace Dev Rules and R3 Audit|Workspace Dev Rules and R3 Audit]]
- [[_COMMUNITY_Antigravity Core Constraints and Skills|Antigravity Core Constraints and Skills]]
- [[_COMMUNITY_Sentinel and Orchestrator Mission Requirements|Sentinel and Orchestrator Mission Requirements]]
- [[_COMMUNITY_Worker Agent Handoffs and Victory Audits|Worker Agent Handoffs and Victory Audits]]
- [[_COMMUNITY_Mod Main Class and Lifecycle Events|Mod Main Class and Lifecycle Events]]
- [[_COMMUNITY_NeoForge Project Guides and Build Workflows|NeoForge Project Guides and Build Workflows]]
- [[_COMMUNITY_Developer Operational Rules and Compiler|Developer Operational Rules and Compiler]]
- [[_COMMUNITY_Mod Client Setup and Events|Mod Client Setup and Events]]
- [[_COMMUNITY_Orchestrator Project Plan and Team Roster|Orchestrator Project Plan and Team Roster]]
- [[_COMMUNITY_Mod Configuration Validation|Mod Configuration Validation]]
- [[_COMMUNITY_Agent Progress Trackers|Agent Progress Trackers]]
- [[_COMMUNITY_Sentinel Verdict and Handoffs|Sentinel Verdict and Handoffs]]
- [[_COMMUNITY_Agent Progress Logging|Agent Progress Logging]]
- [[_COMMUNITY_Content Registration Skill|Content Registration Skill]]
- [[_COMMUNITY_Datagen Orchestration Skill|Datagen Orchestration Skill]]
- [[_COMMUNITY_Gradle Management Skill|Gradle Management Skill]]
- [[_COMMUNITY_Mixin Scaffolding Skill|Mixin Scaffolding Skill]]
- [[_COMMUNITY_Orchestrator Progress Iteration|Orchestrator Progress Iteration]]
- [[_COMMUNITY_Quickplay Runner Skill|Quickplay Runner Skill]]
- [[_COMMUNITY_MDK Template MIT License|MDK Template MIT License]]

## God Nodes (most connected - your core abstractions)
1. `Agent Config, Skills, and Tools Audit Report (R3)` - 19 edges
2. `Workspace Paths and Metadata Concept` - 7 edges
3. `Original User Request Document` - 6 edges
4. `ExampleMod` - 5 edges
5. `newcontent Workflow Pipeline` - 5 edges
6. `Antigravity 2.0 Core Agent Constraints` - 5 edges
7. `Worker R3 Handoff Report` - 5 edges
8. `shipit Workflow Pipeline` - 4 edges
9. `Orchestrator Handoff Report Document` - 4 edges
10. `Git Safe Compiler Skill` - 4 edges

## Surprising Connections (you probably didn't know these)
- `Agent Config, Skills, and Tools Audit Report (R3)` --references--> `Plans Permission Policy`  [EXTRACTED]
  /home/ammar/minecraft-modding-revamped/.agents/worker_r3_handoff.md → /home/ammar/minecraft-modding-revamped/.gemini/policies/plans-policy.json
- `Agent Config, Skills, and Tools Audit Report (R3)` --references--> `Gemini CLI Settings`  [EXTRACTED]
  /home/ammar/minecraft-modding-revamped/.agents/worker_r3_handoff.md → /home/ammar/minecraft-modding-revamped/.gemini/settings.json
- `Agent Config, Skills, and Tools Audit Report (R3)` --references--> `Tool Schemas`  [EXTRACTED]
  /home/ammar/minecraft-modding-revamped/.agents/worker_r3_handoff.md → /home/ammar/minecraft-modding-revamped/.agents/tools/tool_schemas.json
- `Agent Config, Skills, and Tools Audit Report (R3)` --references--> `Content Registration Skill`  [EXTRACTED]
  /home/ammar/minecraft-modding-revamped/.agents/worker_r3_handoff.md → /home/ammar/minecraft-modding-revamped/.agents/workflows/newcontent.json
- `Agent Config, Skills, and Tools Audit Report (R3)` --references--> `Datagen Orchestration Skill`  [EXTRACTED]
  /home/ammar/minecraft-modding-revamped/.agents/worker_r3_handoff.md → /home/ammar/minecraft-modding-revamped/.agents/workflows/newcontent.json

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **Workspace Integrity Milestones** — agents_original_request_r1, agents_original_request_r2, agents_original_request_r3 [EXTRACTED 1.00]
- **Compilation and Testing Toolset** — git_safe_compiler_skill_file, gradle_management_skill_file, quickplay_runner_skill_file [INFERRED 0.85]
- **Asset Reconciliation Toolset** — audio_manifest_builder_skill_file, localization_handler_skill_file, tag_management_skill_file [INFERRED 0.85]
- **Workspace Integrity Verification Flow** — victory_auditor_report_main, agents_worker_r1_handoff_report, agents_worker_r2_handoff_report, worker_r3_handoff_report [INFERRED 0.95]
- **Asset & Resource Verification Skills Group** — audio_manifest_builder_skill_definition, localization_handler_skill_definition, tag_management_skill_definition [EXTRACTED 0.95]
- **Verification and Build Pipeline** — workflows_build, skills_git_safe_compiler, dev_rules_verification_rollback [INFERRED 0.85]
- **Development Workflows Orchestration** — workflows_newcontent, workflows_shipit, dev_rules_workflow_trigger, agents_agents [INFERRED 0.95]

## Communities (24 total, 10 thin omitted)

### Community 0 - "Workspace Dev Rules and R3 Audit"
Cohesion: 0.12
Nodes (17): Advanced Automation & Tool Selection Protocols, Agent Config, Skills, and Tools Audit Report (R3), Handoff: Missing Skills in Workflows, Handoff: Network Isolation Conflict in fetch_modrinth_dependency, Handoff: Path Mismatches in Companion Scripts, Workflow Trigger Protocols, Audio Manifest Builder Skill, Content Registration Skill (+9 more)

### Community 1 - "Antigravity Core Constraints and Skills"
Cohesion: 0.11
Nodes (19): Fail-Fast Protocol, Antigravity 2.0 Core Agent Constraints, Grounding API Enforcement Protocol, Plan Before Action Protocol, Strict Task Atomicity Constraint, Audio Manifest Builder Skill Document, Audio Manifest Reconciliation Protocol, Git Safe Compiler Skill Document (+11 more)

### Community 2 - "Sentinel and Orchestrator Mission Requirements"
Cohesion: 0.15
Nodes (16): No Placeholders Constraint, Sentinel Constraints, Sentinel Briefing Document, Workspace Integrity Verification Mission, Original User Request Document, Requirement R1: Java and Gradle Compilation Audit, Requirement R2: Asset & Resource Integrity Verification, Requirement R3: Agent Config, Skills, and Tools Audit (+8 more)

### Community 3 - "Worker Agent Handoffs and Victory Audits"
Cohesion: 0.19
Nodes (14): Worker R1 (Java & Gradle Compilation) Handoff, Worker R2 Workspace Handoff Report, Audio Manifest Builder Skill, Git Safe Compiler Skill, Localization Handler Skill, Tag Management Skill, Victory Auditor Handoff Report, Victory Audit Report (+6 more)

### Community 4 - "Mod Main Class and Lifecycle Events"
Cohesion: 0.26
Nodes (7): BuildCreativeModeTabContentsEvent, ExampleMod, FMLCommonSetupEvent, IEventBus, ServerStartingEvent, ModContainer, SubscribeEvent

### Community 5 - "NeoForge Project Guides and Build Workflows"
Cohesion: 0.17
Nodes (12): NeoForge Minecraft Mod Project Guide, NeoForge Modding Commands, NeoForge Mod Project Structure, Gemini CLI Settings, TLauncher Mod Testing Procedure, Gemini Workspace Customization Settings, Plans Permission Policy, Minecraft Mod Template README (+4 more)

### Community 6 - "Developer Operational Rules and Compiler"
Cohesion: 0.29
Nodes (6): Developer Operational Rules & Protocols, Human Gatekeeping Protocols, Verification & Rollback Protocols, JAVA_HOME, compiler.sh script, Git Safe Compiler Skill

### Community 7 - "Mod Client Setup and Events"
Cohesion: 0.43
Nodes (4): ExampleModClient, FMLClientSetupEvent, ModContainer, SubscribeEvent

### Community 8 - "Orchestrator Project Plan and Team Roster"
Cohesion: 0.40
Nodes (5): Orchestrator Briefing Document, Orchestrator Team Roster, Orchestrator Project Pattern Workflow, Verification Plan Document, Plan Milestones Concept

### Community 10 - "Agent Progress Trackers"
Cohesion: 1.00
Nodes (3): Victory Auditor Progress Tracker, Worker R2 Progress Tracker, Worker R3 Progress Tracker

## Knowledge Gaps
- **33 isolated node(s):** `compiler.sh script`, `JAVA_HOME`, `Object`, `Tool Schemas`, `Workspace Integrity Verification Mission` (+28 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **10 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Agent Config, Skills, and Tools Audit Report (R3)` connect `Workspace Dev Rules and R3 Audit` to `NeoForge Project Guides and Build Workflows`, `Developer Operational Rules and Compiler`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._
- **Why does `Antigravity 2.0 Core Agent Constraints` connect `Antigravity Core Constraints and Skills` to `Sentinel and Orchestrator Mission Requirements`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Why does `No Placeholders Constraint` connect `Sentinel and Orchestrator Mission Requirements` to `Antigravity Core Constraints and Skills`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **What connects `compiler.sh script`, `JAVA_HOME`, `Object` to the rest of the system?**
  _45 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Workspace Dev Rules and R3 Audit` be split into smaller, more focused modules?**
  _Cohesion score 0.12380952380952381 - nodes in this community are weakly interconnected._
- **Should `Antigravity Core Constraints and Skills` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._