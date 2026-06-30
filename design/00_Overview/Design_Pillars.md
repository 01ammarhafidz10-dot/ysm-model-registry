# Design Pillars

These five non-negotiable core pillars govern the design, gameplay balancing, and code architecture of the mod. Every feature added must align with these pillars.

---

## ⚡ Pillar 1: Mana-Tech Synergy (Unified Systems)
*Magic and technology are not separate playstyles; they are two sides of the same coin.*
* **Rule**: You must never be able to complete the mod by playing *only* magic or *only* industrial tech. 
* **Implementation**: Automation (tech) is powered by refining mana crystals, and high-tier magic (combat skills/weapons) requires industrial assembly and scroll compilation.

## 🎨 Pillar 2: High-Impact Anime Feedback (Audio-Visual Feel)
*Combat and actions must look and feel over-the-top, responsive, and stylized.*
* **Rule**: Visuals must reject standard voxel particles in favor of flat, cel-shaded custom 2D illustrations with emissive glow shaders.
* **Implementation**: Weapon swings leave glowing slash trails, spells trigger high-saturation elemental bursts, and hits clip/shake the camera for impact feedback, backed by a hybrid synth-orchestral soundscape.

## 🛡️ Pillar 3: Lane-Based Strategic Defense (Anti-Griefing)
*Defending your colony should require strategy, not rebuild fatigue.*
* **Rule**: Enemies do not destroy or break placed blocks. Perimeter walls must not nullify the challenge.
* **Implementation**: The colony grid creates paths (lanes) for raiders to flow through. Defense is built around Tower Defense mechanics (turrets, traps) and RTS troop control (guard posts, companions).

## ⚡ Pillar 4: Data-Driven Performance (Optimized Code)
*The mod must scale to large population sizes without causing server TPS lag.*
* **Rule**: Avoid ticking loops that scan blocks, and reject registry bloat in favor of modular components.
* **Implementation**: We register only base weapon frames and drive all behavior using NeoForge Data Components. Building data is cached in memory for $O(1)$ lookup during audits, bypassing chunk reads.

## 🏆 Pillar 5: Unified Multi-Sector Gating (Balanced Pacing)
*Colony growth, player power, and dungeon exploration must progress in lockstep.*
* **Rule**: You cannot rush to endgame gear without building a colony, and you cannot upgrade your colony without exploring dungeons.
* **Implementation**: Town Hall upgrades require unified gates—achieving minimum reputation standings, defeating specific dungeon bosses, and establishing local building dependencies.
