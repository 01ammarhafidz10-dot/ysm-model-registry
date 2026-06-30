# Block Registry

This document lists the foundational custom blocks registered in the mod, detailing their functionality, properties, and role in the gameplay loops.

---

## ⚡ 1. The Infrastructure Pylon (Construction Node)
* **Block ID**: `mod:infrastructure_pylon`
* **Purpose**: 
  - Acts as the physical anchor for the *Scaffold-Phased Construction Matrix*.
  - When placed, it logs its coordinates to the colony grid navigation map, registering the structure's location.
* **Properties**:
  - Uses translucent rendering layers to support client-side 3D structural blueprint previews.
  - Can only be mined/removed by the colony owner or authorized players.

---

## 💎 2. Mana Crystal Ore
* **Block ID**: `mod:mana_crystal_ore`
* **Purpose**: 
  - The primary source of raw mana crystals discovered in subterranean mines and Overworld ruins.
  - Drops *Mana Crystal* items when mined with an appropriate pickaxe tier.
* **Properties**:
  - Features emissive, glowing texture maps that ignore traditional ambient world lighting, making it stand out in dark caves.
  - Mining level requirement: Iron Pickaxe (Tier 2) or higher.

---

## ⚒️ 3. The Runic Modification Anvil
* **Block ID**: `mod:runic_modification_anvil`
* **Purpose**: 
  - The primary workstation block utilized to read, edit, and modify weapon Data Components.
  - Interacting with it opens a custom UI container where players can upgrade stats, slot spell scrolls, or toggle weapon transformation components.
* **Properties**:
  - Requires a nearby powered grid (FE) to perform high-tier upgrades.

---

## 🛡️ 4. Modular Defense Base (Guard Post)
* **Block ID**: `mod:guard_post`
* **Purpose**: 
  - Registers a defense node on the colony grid navigation map.
  - Acts as a tactical anchor to deploy automated turrets or assign hired guards (Knights/Rangers) to stand watch.
* **Properties**:
  - Emits local particle boundaries when selected, showing the guards' defensive range.
