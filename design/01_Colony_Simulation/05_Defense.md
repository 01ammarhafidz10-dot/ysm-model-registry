# Colony Defense & Raid Mechanics

Colony defense operates as a **Lane-Based Strategic Defense (Hybrid TD/RTS)**. Instead of destructive block-breaking, raids are structured around tower defense lane pathing, automated turrets, RTS guard positioning, and player-led RPG party combat.

---

## 🗺️ 1. The Pathing Engine: Colony Grid Navigation
To prevent players from completely boxing out raids while eliminating the frustration of block destruction, raiders follow a structured pathing grid:

* **Colony Grid Map**: Every building placed in the colony registers its coordinates to a dynamic navigation grid, creating natural "streets" or "lanes."
* **Spawn & Target**: Raiders spawn at the colony's claimed perimeter and are hardcoded to follow these lanes, pathing towards the central **Town Hall (Colony Hub)**.
* **No Block Breaking**: Raiders will not break walls or mine blocks unless a path is completely sealed off. If a lane is open, they will strictly follow it, allowing players to design strategic choke points and defenses.

---

## 🛡️ 2. The Defensive Matrix (Three Tiers)
Defense is divided into three buildable asset categories:

### A. Mana-Tech Turrets (Static Defense)
Static, automated firing structures that require energy (FE) or mana inputs:
* *Tesla Arc*: Single-target lightning damage. Chains to adjacent targets. Beats Water types.
* *Mana Burner*: AoE fire-spray. Melts armor and applies burning. Beats Earth types.
* *Frost Emitter*: Slows movement speed. Applies water status, making targets vulnerable to Lightning.

### B. Guard Posts (RTS Units)
Rally markers placed by the player to station defense units:
* *Knight Squads*: Melee blockades that stand at the post, intercepting and tanking raiders.
* *Ranger Squads*: Archer units that stand behind barriers, shooting elemental arrows down lanes.

### C. Tactical Traps (Disposable Obstacles)
Floor blocks placed directly in the lanes that trigger on contact:
* *Spike Trap*: Deals physical damage and inflicts bleed (DOT).
* *Tar Pit*: Drastically reduces movement speed in a 3x3 area.
* *Conductive Plate*: Amplifies lightning damage taken by 50% for 5 seconds.

---

## ⚔️ 3. Active Combat & RPG Party Integration
During a raid, the player does not fight alone:
* **The Party System**: Players form a combat party with up to 3 hired **Anime Companions** (recruited from the Tavern or rescued from Dungeons).
* **Command System**: The player can issue simple RTS-style orders to their party:
  - *Hold Line*: Station companions at a specific choke point.
  - *Follow Me*: Gather the party to push back a breakthrough.
  - *Focus Target*: Direct companions to target high-value Boss Raiders.
* **Boss Raiders**: Specialized elite enemies that spawn in final waves, featuring unique anime-style attack patterns, elemental shields, and rare loot drops.
