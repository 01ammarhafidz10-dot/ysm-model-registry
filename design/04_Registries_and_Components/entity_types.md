# Mob & Entity Registry

This document lists the foundational custom mob and defender entities registered in the mod, detailing their AI behaviors, combat parameters, and role in base defense and raid engines.

---

## 🏃 1. The Standard Lane Raider (Scavenger Grunt)
* **Entity ID**: `mod:scavenger_grunt`
* **Purpose**: The baseline testing entity for your lane defense engine.
* **Combat Parameters**: 
  - Melee attacker. Low health and damage, but spawns in large numbers during raids.
* **AI Parameters**:
  - **Grid Navigation**: Ignores random world pathfinding nodes. Instead, it prioritizes traveling sequentially through registered colony infrastructure positions (lanes) on the navigation map to reach the Town Hall.

---

## 🤖 2. The High-Value Target (Aether-Tech Construct)
* **Entity ID**: `mod:aether_tech_construct`
* **Purpose**: A heavily armored elite mob used to test the active combat elemental matrix and companion party targeting priorities.
* **Combat Parameters**:
  - Ranged attacker shooting shock projectiles. High health and armor.
* **AI Parameters**:
  - **Localized Shielding**: Employs an active shield that absorbs 80% of damage unless struck by an element it is weak against (Lightning/Water).
  - **Sentry Target Priorities**: Targets static defense turrets first if its primary movement path along the colony lane is completely obstructed.

---

## 🛡️ 3. The Hired Defender (Colony Knight)
* **Entity ID**: `mod:colony_knight`
* **Purpose**: The baseline ally entity used to test squad commanding and real-time defense behavior.
* **Combat Parameters**:
  - Melee tank. High armor and knockback resistance.
* **AI Parameters**:
  - **Rally Markers**: Listens for player rally commands and moves to defend a fixed boundary area (e.g. 8-block radius) around their assigned Guard Post.
  - **Threat Aggro**: Intercepts and pulls threat from passing raiders, keeping them away from fragile builders and couriers.
