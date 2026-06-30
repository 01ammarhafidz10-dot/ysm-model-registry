# Colony Hub & Town Hall Progression

The Town Hall (Colony Hub) is the administrative core of the settlement. It claims territory, governs citizen limits, and acts as the master progression anchor for the entire mod.

---

## 🏛️ 1. Multi-Sector Gating Matrix
Upgrading the Town Hall to a higher tier requires satisfying four distinct category requirements:

1. **Economic Blueprints**: The player must purchase the corresponding *Architectural Blueprint* item from a Faction Merchant (Mage Guild or Aether-Tech Corp) using colony currency.
2. **Dungeon/RPG Milestone**: Evaluates player state flags. The player must have defeated designated world/dungeon bosses (e.g., to upgrade to Tier 3, the Corporate Reactor boss must be cleared).
3. **Faction Reputation**: The colony must have reached a minimum reputation standing (e.g., Tier 2 requires "Friendly" with the Scavenger Guild).
4. **Sector Infrastructure Audit**: The colony territory must contain a minimum threshold of secondary structures (e.g., to upgrade the Town Hall, you must possess at least 1 Warehouse, 2 Guard Posts, and 4 Citizen Huts of matching tier).

---

## 📊 2. Town Hall Upgrade Tiers

| Tier | Claim Radius (Chunks) | Citizen Cap | Unlocked Sub-Buildings | Gating Requirements |
|:---:|:---:|:---:|---|---|
| **1** | 4 Chunks (64x64) | 4 | Tavern, Builder Hut, Citizen Hut | Founding Block placed |
| **2** | 6 Chunks (96x96) | 10 | Warehouse, Courier Hut, Guard Post | Blueprint (Scavenger Guild) · Defeat Mini-Dungeon Boss · 2 Citizen Huts (T1) |
| **3** | 8 Chunks (128x128) | 20 | Mine, Lumberjack, Combat Academy | Blueprint (Mage Guild) · Defeat Corporate Reactor Boss · Warehouse (T2) · 4 Huts (T2) |
| **4** | 10 Chunks (160x160) | 35 | University, Smeltery, Enchanter | Blueprint (Aether-Tech) · Defeat Mech Construct Boss · Combat Academy (T3) · 3 Guard Posts (T3) |
| **5** | 12 Chunks (192x192) | 50 | Barracks, Portal Stabilizer | Guild Synergy Blueprint · Defeat Aether Dragon Boss · University (T4) · 6 Huts (T4) |

---

## 🖥️ 3. GUI Dashboard & Permissions
The Town Hall block provides an interactive management screen:
* **Colony Roster**: Displays citizen stats, happiness (hunger, safety, shelter), and current jobs.
* **Permissions Panel**: Manage player interactions (Owner, Officer, Friend, Neutral) to prevent block griefing within the claimed chunk boundary.
* **Sector Logistics**: Displays colony power generation (FE), fluid mana levels, active delivery queues, and alert states.

---

## ⚡ 4. Server-Side Optimization (Performance)
* **Event-Driven Updates**: When any building finishes an upgrade cycle, it broadcasts a `ColonyBuildingUpgradeEvent`.
* **Central Data Cache**: The server maintains a lightweight in-memory cache of all registered building locations, types, and tiers. 
* **O(1) Verification**: The Town Hall upgrade audit queries this memory cache instantly in `O(1)` time. This completely eliminates heavy real-time block scanning or chunk loading on the main server thread, preventing TPS lag.
