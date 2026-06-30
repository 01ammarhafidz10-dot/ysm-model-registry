# Game Design Wiki - Minecraft Mod Project

Welcome to your Game Design Document (GDD) Wiki. This is a living document and database designed to organize your mod's core vision, mechanics, progression, registries, and asset roadmaps.

## 📁 Directory Index

### [00_Overview](file:///home/ammar/minecraft-modding-revamped/design/00_Overview/)
* [Executive_Summary.md](file:///home/ammar/minecraft-modding-revamped/design/00_Overview/Executive_Summary.md) — Elevator pitch, pillars, core theme, and player experience goals.
* [Design_Pillars.md](file:///home/ammar/minecraft-modding-revamped/design/00_Overview/Design_Pillars.md) — The non-negotiable rules of game feel and balance.
* [Gameplay_Loops.md](file:///home/ammar/minecraft-modding-revamped/design/00_Overview/Gameplay_Loops.md) — Mapping out the hybrid loop of Colony Sim, RPG, and Dungeon crawling.

### [01_Colony_Simulation](file:///home/ammar/minecraft-modding-revamped/design/01_Colony_Simulation/)
* [AI_Job_Selection.md](file:///home/ammar/minecraft-modding-revamped/design/01_Colony_Simulation/AI_Job_Selection.md) — Citizens prioritizing tasks and choosing roles.
* [Citizen_Needs.md](file:///home/ammar/minecraft-modding-revamped/design/01_Colony_Simulation/Citizen_Needs.md) — Mood, hunger, shelter, and population formulas.
* [Courier_Pathfinding.md](file:///home/ammar/minecraft-modding-revamped/design/01_Colony_Simulation/Courier_Pathfinding.md) — Request/delivery priority logic and inventory movement.

### [02_RPG_Systems](file:///home/ammar/minecraft-modding-revamped/design/02_RPG_Systems/)
* [Player_Stats.md](file:///home/ammar/minecraft-modding-revamped/design/02_RPG_Systems/Player_Stats.md) — Core attributes, health pool math, and weapon multipliers.
* [Factions_and_Standing.md](file:///home/ammar/minecraft-modding-revamped/design/02_RPG_Systems/Factions_and_Standing.md) — Faction rep, player alignments, and trade discounts.
* [Leveling_and_XP.md](file:///home/ammar/minecraft-modding-revamped/design/02_RPG_Systems/Leveling_and_XP.md) — XP curves and level-up unlocks.

### [03_Dungeon_Crawler](file:///home/ammar/minecraft-modding-revamped/design/03_Dungeon_Crawler/)
* [Combat_System.md](file:///home/ammar/minecraft-modding-revamped/design/03_Dungeon_Crawler/Combat_System.md) — Elemental RPS matrix, active combat triggers, cooldowns.
* [World_Gen_and_Jigsaws.md](file:///home/ammar/minecraft-modding-revamped/design/03_Dungeon_Crawler/World_Gen_and_Jigsaws.md) — Ore generation, biome layouts, jigsaw room generation rules.

### [04_Registries_and_Components](file:///home/ammar/minecraft-modding-revamped/design/04_Registries_and_Components/)
* [blocks.md](file:///home/ammar/minecraft-modding-revamped/design/04_Registries_and_Components/blocks.md) — Block stats (blast resistance, mining tool, hardness).
* [items.md](file:///home/ammar/minecraft-modding-revamped/design/04_Registries_and_Components/items.md) — Weapons, tools, gear, keys, materials.
* [entity_types.md](file:///home/ammar/minecraft-modding-revamped/design/04_Registries_and_Components/entity_types.md) — Mobs, bosses, loot tables, spawning bounds.
* [data_components.md](file:///home/ammar/minecraft-modding-revamped/design/04_Registries_and_Components/data_components.md) — Data Components metadata (mana, cooldowns, skills).

### [05_Client_and_UI](file:///home/ammar/minecraft-modding-revamped/design/05_Client_and_UI/)
* [HUD_Overlay.md](file:///home/ammar/minecraft-modding-revamped/design/05_Client_and_UI/HUD_Overlay.md) — Screen overlays, mana bars, colony grids.
* [Particle_and_Sound_Spec.md](file:///home/ammar/minecraft-modding-revamped/design/05_Client_and_UI/Particle_and_Sound_Spec.md) — Visual and audio assets direction.

---

## 📋 General Rules of the Wiki
1. **Single Source of Truth (SST)**: Never list a block/item's stats in multiple places. Modify its primary entry in the `04_Registries_and_Components/` catalog.
2. **20-Page Rule**: Keep documentation concise. If a system gets too large, split it into specific sub-system files.
3. **No Deletions**: Obsolete ideas must be moved to `99_Archive/` rather than deleted.
