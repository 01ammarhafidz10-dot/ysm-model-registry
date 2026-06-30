# Items & Weapon Architecture

Rather than registering hundreds of unique sword and gun items, the mod utilizes a **Unified Modular Weapon Component Specification**. Core weapon types are registered as clean base frames, and all behavior, scaling, transforms, and skills are driven dynamically using NeoForge 1.21.1 **Data Components**.

---

## ⚔️ 1. Registered Weapon Frames
The mod registers only four primary combat items as distinct classes:
* **Standard Sword**: Fast, single-target melee weapon.
* **Buster Greatsword**: Slow, high-damage weapon with a wide sweep radius.
* **Crescent Scythe**: Mid-range melee weapon with large crowd-control cleave.
* **Mana Bow**: Ranged projectile weapon that shoots elemental charges.

---

## ⚡ 2. Data Component Specifications (SST)
The behavior of each weapon instance is determined by custom NeoForge `DataComponentType` registrations:

### A. `mod:weapon_stats` (Dynamic Scaling)
Tracks basic performance attributes. Upgrades at the anvil scale these stats directly, allowing any base weapon frame to scale to endgame stats:
```json
{
  "base_damage": 25.0,
  "attack_speed": 1.2,
  "upgrade_tier": 3,
  "max_upgrade_tier": 10
}
```

### B. `mod:runic_slots` (Skills & Modifiers)
Functions similarly to Minecraft Dungeons, storing the active spell scrolls and passive modifiers slotted into the weapon:
```json
{
  "max_slots": 3,
  "slots": [
    { "type": "active", "skill_id": "spell_fire_slash" },
    { "type": "passive", "modifier_id": "mod_mana_drain_t1" },
    { "type": "empty" }
  ]
}
```

### C. `mod:transform_state` (Transformable Weapons)
Handles dual-purpose weapon transformations (e.g. Scythe to Gun):
* **Melee State**: Uses standard sword/tool attributes for swing damage and sweep.
* **Ranged State**: Intercepts use-clicks via a custom packet hook to trigger projectile firing behaviors instead of swinging.
```json
{
  "is_transformable": true,
  "is_transformed": false,
  "ranged_projectile_type": "mod:mana_shot"
}
```

---

## 🎨 3. Client Render Layer
To avoid registering separate model files for every upgrade and state, the client dynamically overrides the item's appearance:
* **Model Predicates**: Vanilla item model JSON overrides read the components:
  - `mod:is_transformed`: Switches the 3D model from melee (e.g., Scythe) to ranged (e.g., Gun).
  - `mod:glow_tier`: Adds glowing emissive runic textures that intensify based on the upgrade tier.
* **Flashy Animations**: Custom attack swings trigger screen shakes and glowing impact sweep trails based on the active elemental skill.
