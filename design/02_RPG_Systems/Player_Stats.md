# Player Stats & Attributes

Character attributes govern your combat, magic, defense, and colony interaction capabilities. Gains scale linearly up to a soft-cap of 50 points, after which gains are halved to prevent over-powered scaling.

---

## 📊 1. Base Stats (Level 1)
Every character starts with these default baseline stats:
* **Max Health (HP)**: 100 (equivalent to 10 full Minecraft Hearts)
* **Max Mana**: 100
* **Mana Regeneration**: 5.0 Mana per second
* **Physical Damage Multiplier**: 1.0x
* **Spell Power Multiplier**: 1.0x
* **Movement Speed**: 1.0x (standard Minecraft run speed)
* **Base Armor**: 0

---

## ⚡ 2. Attribute Scaling Formulas

### Strength (STR)
Governs heavy weapons, physical durability, and raw power.
* **1 to 50 points**: +1.0% Melee Damage · +0.2 Armor Points per point.
* **51+ points (Soft-Capped)**: +0.5% Melee Damage · +0.1 Armor Points per point.

### Intelligence (INT)
Governs magical abilities, mana capacity, and energy efficiency.
* **1 to 50 points**: +5.0 Max Mana · +2.0% Spell Power · +0.1 Mana Regen/sec per point.
* **51+ points (Soft-Capped)**: +2.5 Max Mana · +1.0% Spell Power · +0.05 Mana Regen/sec per point.

### Endurance (END)
Governs overall health pool, stamina, and stun resistance.
* **1 to 50 points**: +5.0 Max Health · +0.5% Knockback Resistance per point.
* **51+ points (Soft-Capped)**: +2.5 Max Health · +0.25% Knockback Resistance per point.

### Agility (AGI)
Governs movement speed, dodging attacks, and reaction times.
* **1 to 50 points**: +0.5% Movement Speed · +0.4% Dodge Chance per point.
* **51+ points (Soft-Capped)**: +0.25% Movement Speed · +0.2% Dodge Chance per point.

### Dexterity (DEX)
Governs attack velocity, reload speed, and crit rate.
* **1 to 50 points**: +1.0% Weapon Attack Speed · +0.4% Critical Strike Chance per point.
* **51+ points (Soft-Capped)**: +0.5% Weapon Attack Speed · +0.2% Critical Strike Chance per point.

### Charisma (CHA)
Governs economic discounts and colony management efficiency.
* **1 to 50 points**: -0.5% Shop Trade Prices · +1.0% Citizen Work Productivity per point.
* **51+ points (Soft-Capped)**: -0.25% Shop Trade Prices · +0.5% Citizen Work Productivity per point.

---

## 🔮 3. Mana & Spell Casting
* **Depletion**: Casting active skills slotted in your *Scroll-Fused Weapons* drains Mana.
* **Recovery**: Mana regenerates naturally over time. Players can also consume **Mana Batteries** (crafted and charged in colony factories using raw mana crystals) to instantly restore mana in combat.
