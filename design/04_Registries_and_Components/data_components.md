# Data Components Registry

The mod utilizes NeoForge 1.21.1 **Data Components** to attach custom data structures directly to item stacks. This document lists the registered components, their Java records, JSON codecs, and synchronization rules.

---

## ⚡ 1. Registered Component Types

### A. `mod:weapon_stats`
Holds the physical scaling stats of a weapon. Synced to the client for tooltips and rendering.
* **Java Record Class**: `WeaponStatsRecord`
* **Fields**:
  - `double base_damage` (Base damage modifier)
  - `double attack_speed` (Base weapon attack speed)
  - `int upgrade_tier` (Current anvil upgrade level)
* **Codec Mapping**:
  ```json
  {
    "base_damage": "double",
    "attack_speed": "double",
    "upgrade_tier": "int"
  }
  ```

### B. `mod:runic_slots`
Holds the spell slots and modifiers. Synced to the client.
* **Java Record Class**: `RunicSlotsRecord`
* **Fields**:
  - `int max_slots` (Maximum available slots)
  - `List<RunicSlotEntry> slots` (List of active and passive skills)
* **RunicSlotEntry Fields**:
  - `String slot_type` (`"active"` or `"passive"`)
  - `String skill_id` (e.g. `"spell_fire_slash"`, `"empty"`)

### C. `mod:transform_state`
Tracks transformable states (e.g. sword to gun). Synced to the client to trigger model overrides.
* **Java Record Class**: `TransformStateRecord`
* **Fields**:
  - `boolean is_transformable` (True if weapon can toggle modes)
  - `boolean is_transformed` (True if currently in ranged mode)
  - `String projectile_id` (Registry ID of shot projectile)

### D. `mod:mana_charge`
Holds item-specific mana charge (used for staves, scrolls, and rechargeable weapons). Synced to the client.
* **Java Record Class**: `ManaChargeRecord`
* **Fields**:
  - `int current_mana` (Active charge level)
  - `int max_mana` (Maximum charge limit)
  - `boolean is_rechargeable` (True if compatible with factory batteries)

---

## 🔄 2. Client-Server Synchronization
To maintain high performance and prevent network bloat:
* **Auto-Syncing Codecs**: All component registries use NeoForge's built-in codec serialization. When an item stack's component changes on the server (e.g., an active skill is cast or stats are upgraded), NeoForge automatically serializes and syncs the updated data packet to the client.
* **Tooltip Rendering**: Client-side tooltips read the components to display stats, active skills, and energy bars dynamically:
  - Renders a custom **Durability/Energy Bar** on the item icon based on `mod:mana_charge`.
  - Lists the active skills in the item description based on `mod:runic_slots`.
