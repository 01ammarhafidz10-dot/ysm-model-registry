# Leveling & RPG Progression

Progression blends traditional XP-based character leveling with colony-based class academies, talent trees, and memory scroll decryption.

---

## 📈 1. Character Level-Up & Stat Points
* **Earning XP**: Players gain RPG Experience Points (separate from vanilla Minecraft XP) by defeating dungeon mobs, completing raids, and helping the colony.
* **Leveling Up**: Reaching a new level awards **Stat Points**.
* **Stat Distribution**: Players manually distribute these points in their character dashboard into six core attributes:
  - **Strength**: Increases melee damage, knockback, and physical armor.
  - **Dexterity**: Increases attack speed, reload speed, and critical strike chance.
  - **Endurance**: Increases maximum health and reduces physical damage taken.
  - **Intelligence**: Increases spell power, maximum mana pool, and mana regeneration.
  - **Agility**: Increases movement speed, dodge chance, and jump height.
  - **Charisma**: Reduces merchant trade costs and boosts citizen happiness levels.

---

## 🏛️ 2. Class Academies (Convergent Modular Archetypes)
Classes are chosen at the colony's **Combat Academy**. The mod utilizes a unified modular architecture where all classes share standard mathematical progression, but are customized via cosmetic skins and class-exclusive "Apex Nodes":

### A. Thematic Data Skinning (Shared Utility Logic)
General utility upgrades (e.g. logistics speed, mining speed, health extensions) share identical backend math matrices to ensure perfect mechanical balance. However, the client renders them with class-specific skins:
* **The Mage (`class:mage`)**: Unlocking a production speed boost spawns a *glowing mana-sprite* (cyan) with chime audio cues.
* **The Engineer (`class:engineer`)**: Unlocking the same speed boost spawns a *mechanical crawler drone* (copper/metal) with metallic clinking sounds.
* **The Necromancer (`class:necromancer`)**: Unlocking the speed boost spawns a *soul-bound phantom* (ghostly purple) with ghostly sound effects.
* **The Cyber-Shinobi (`class:cyber_shinobi`)**: Unlocking the speed boost spawns a *digital holo-projector* (neon green) with electronic static hums.
* *All four entities modify the exact same underlying `colony_production_velocity` attribute.*

### B. Exclusive Apex Signatures (Build Asymmetry)
True gameplay variety is secured via **Apex Nodes** located at the ends of the talent branches. These nodes execute completely unique, class-exclusive code blocks (Signature Moves):
* **Mage Apex: *Mana Storm***
  - *Trigger*: Passive/Active toggle.
  - *Effect*: Triggers a high-density, elemental area-of-effect overcharge. Spells cost 0 Mana for 6 seconds and hit all targets in a 12-block radius.
* **Engineer Apex: *Sentry Overdrive***
  - *Trigger*: Active ability.
  - *Effect*: Instantly overcharges all nearby automated colony turrets, doubling their firing velocity and reload speed for 12 seconds.
* **Necromancer Apex: *Soul Harvest***
  - *Trigger*: Passive on Raid Boss death.
  - *Effect*: Materializes an elite independent boss entity from the fallen raider, which fights as an ally during dungeon crawls and defends guard posts.
* **Cyber-Shinobi Apex: *Shadow Blitz***
  - *Trigger*: Active ability.
  - *Effect*: Executes a sequence of rapid, zero-velocity teleportation strikes against up to 5 nearby targets, dealing high-impact critical physical damage.

---

## 🌀 3. The Colony University: Decryption & Talents
The colony **University / Library** is the hub for high-tier character progression.

### A. Passive Talent Upgrades (Mana Essence)
* **Mana Essence**: A rare drop obtained from dungeon bosses and raid waves.
* **Talent Nodes**: Players spend Mana Essence at the University to unlock global, permanent passive buffs (e.g., +5% Movement Speed, +10% Health Regeneration).

### B. Scroll Decryption (Active Skills)
* **Corrupted Memory Scrolls**: Damaged, ancient scrolls found in corporate dungeon ruins.
* **Decryption Grid**: Players use the University's database terminals to decrypt these scrolls by spending Mana Essence, unlocking new **Active Skills** (e.g. *Fire Slash*, *Lightning Dash*).
* **Scroll Printing**: Once decrypted, the player can print copyable **Magic Scrolls** to slot into their weapon frames.

---

## 👥 4. Companion & Defender Leveling
Recruited combat companions and colony guard defenders progress dynamically alongside the player.

### A. XP & Stat Allocation
* **Combat Experience**: Companions and active guards earn XP when participating in combat (assisting in dungeon sweeps or defending lanes during raids).
* **Role-Based Auto-Allocation**: When a companion levels up, their earned stat points are automatically distributed based on their combat archetype class:
  - *Knights*: Prioritize Strength (70%) and Endurance (30%).
  - *Mages*: Prioritize Intelligence (80%) and Endurance (20%).
  - *Rangers/Shinobi*: Prioritize Agility (60%) and Dexterity (40%).

### B. Level Caps Locked by Colony Tier
To ensure companions do not become overpowered early, their level thresholds are gated by the structural upgrades of the colony:
* **Tavern / Barracks Tier 1**: Level Cap 10
* **Tavern / Barracks Tier 2**: Level Cap 20
* **Tavern / Barracks Tier 3**: Level Cap 30
* **Tavern / Barracks Tier 4**: Level Cap 40
* **Tavern / Barracks Tier 5**: Level Cap 50 (Max Level)

### C. Gear Customization
Companions can be equipped with standard armors and **Scroll-Fused Weapons** matching their class. They will automatically cast the weapon's bound scroll skills during combat using their own mana pools.
