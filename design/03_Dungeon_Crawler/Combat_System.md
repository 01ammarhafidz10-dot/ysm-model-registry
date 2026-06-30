# Combat System & Elemental RPS

Combat combines fast-paced, anime-style active skills slotted into weapons with an elemental Rock-Paper-Scissors (RPS) modifier system.

---

## ⚔️ Scroll-Fused Weapons
Weapons do not have hardcoded spells. Instead, they act as modular frames that hold active abilities using Minecraft's Data Components system.

1. **Weapon Frame**: Giant Swords, Katana, Scythe, Bows. These determine basic stats (Attack Damage, Attack Speed, Reach).
2. **Spell Slots**: Weapons have slots for one or more **Magic Scrolls**.
3. **Scroll Insertion**: Placing a Weapon and a Magic Scroll in a *Scroll Compiler* table binds the scroll's active skill to the weapon.
4. **Casting**: Right-clicking with the weapon consumes Mana to cast the bound anime skill.

---

## 🌀 Anime Active Skills
Active weapon skills trigger flashy, high-impact anime-style effects:
* **Fire Slash**: The player swings, launching a spinning crescent projectile of fire that pierces enemies and applies a burn DOT (Damage Over Time).
* **Lightning Dash**: The player teleports forward 8 blocks, leaving a trail of lightning bolts that strikes all enemies in the path.
* **Earth Wall**: The player slams their weapon down, spawning a temporary 3x2 barrier of earth blocks to shield them from projectiles.

---

## ⚡ Elemental RPS Modifier Matrix
Every active skill and elemental weapon has an associated element. When attacking an enemy with a specific elemental defensive type, the damage is scaled according to the Rock-Paper-Scissors rules:

| Attacking \ Defending | Fire | Water | Earth | Lightning | Physical |
|---|---|---|---|---|---|
| **Fire** | 0.5x | 0.5x | 1.5x | 1.0x | 1.0x |
| **Water** | 1.5x | 0.5x | 1.0x | 0.5x | 1.0x |
| **Earth** | 1.0x | 1.5x | 0.5x | 1.5x | 1.0x |
| **Lightning** | 1.0x | 1.5x | 0.5x | 0.5x | 1.0x |
| **Physical** | 1.0x | 1.0x | 1.0x | 1.0x | 1.0x |

### Rules:
* **Strength Advantage**: Attacking an element you beat deals **1.5x damage** (e.g. Fire vs. Earth).
* **Weakness Disadvantage**: Attacking an element that beats you deals **0.5x damage** (e.g. Fire vs. Water).
* **Same-Element Resist**: Attacking an enemy of the same element deals **0.5x damage** (e.g. Fire vs. Fire).
* **Neutral**: Physical damage is unaffected by elemental advantages.
