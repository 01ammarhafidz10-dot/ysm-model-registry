# Construction & Building Upgrades

Construction avoids performance-heavy block-by-block pathfinding by utilizing a **Scaffold-Phased Construction Matrix**. The system utilizes an asynchronous, phase-based batching engine to materialize structures while maintaining high visual immersion.

---

## 📐 1. Visual Interface: The Boundary Grid
Before construction begins, the player selects and positions a schematic:
* **Build Tool Wand**: A specialized tool used to select, rotate, raise, or lower 3D blueprints in the world.
* **Particle Grid Outline**: A client-side particle grid displays the boundary box of the structure, color-coded by alignment (Green = Valid, Red = Obstructed/Outside Colony claims).

---

## 🏃 2. Builder NPC AI & Anchor Coordinates
Unlike traditional mods where the Builder must pathfind to every single coordinate:
* **Macro Anchor Points**: The system registers 4 to 8 local site markers around the building foundation.
* **AI Pathing**: The Builder NPC walks exclusively between these macro anchors (e.g., standing at the front-left marker to build the foundation, then moving to the back-right to build the walls).
* **Construction State**: While standing at an anchor, the Builder performs hammering/tooling animations, triggering local sound effects.

---

## ⚡ 3. The Batch Materialization Engine
To protect server TPS, blocks are placed in bulk phases:

### A. Construction Phases
Every building schematic is split into 3 distinct functional phases:
1. **Phase 1: Foundations & Flooring**: Excavates the land and places the base blocks.
2. **Phase 2: Enclosure (Walls & Roof)**: Places the structural frame, walls, windows, and roof.
3. **Phase 3: Workstations & Interior**: Places chests, lighting, decorations, and the functional workstation blocks.

### B. Materialization Loop
* **Resource Collection**: The Builder requests the block requirements for the current Phase from the Warehouse.
* **Tick-Scheduled Batching**: Once materials are in the Builder's inventory, the server waits for a scheduled tick window (e.g., every 60 ticks / 3 seconds) and applies a batched `level.setBlock()` operation for that entire phase layer.
* **Visual Effects**: The batched placement triggers high-density particle bursts (smoke, dust, sparks) and wood/stone impact sound effects at the modified coordinates to simulate instant assembly.

---

## 🏛️ 4. Hierarchical Building Dependency Tree
Structures must develop in balance. Building upgrades are constrained by prerequisites to prevent rushed progression:

```mermaid
graph TD
    TH5["Town Hall Tier 5"] --> TH4["Town Hall Tier 4"]
    TH4 --> TH3["Town Hall Tier 3"]
    TH3 --> TH2["Town Hall Tier 2"]
    
    TH2 --> Hut2["Citizen Hut Tier 2"]
    TH2 --> Wh2["Warehouse Tier 2"]
    
    TH3 --> Acad3["Combat Academy Tier 3"]
    TH3 --> Mine3["Mine Tier 3"]
    
    TH4 --> Uni4["University Tier 4"]
    
    TH5 --> Barr5["Barracks Tier 5"]
```

* **The Core Cap**: A workstation's tier cannot exceed the current tier of the Town Hall.
* **The Worker Cap**: A citizen's maximum professional skill level is capped by the tier of their workplace (e.g., a Miner in a Tier 2 Mine can reach a maximum mining skill of 40). Upgrading the building unlocks higher skill caps.
