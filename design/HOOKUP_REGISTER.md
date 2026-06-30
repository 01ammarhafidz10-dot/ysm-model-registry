# Dependency Hookup Register

This register tracks all placeholder stubs and dependencies that rely on systems not yet implemented. It ensures compilation safety while providing a roadmap for future integration.

---

## 📋 Active Placeholders (Pending Hookups)

### 1. Mage Guild Reputation Check
* **ID**: `mage_guild_rep`
* **Target File**: [TownHallBlockEntity.java](file:///home/ammar/minecraft-modding-revamped/src/main/java/com/example/examplemod/block/entity/TownHallBlockEntity.java)
* **Anchor**: `// HOOKUP: mage_guild_rep`
* **Required System**: `02_RPG_Systems/Factions_and_Standing.md` (Reputation database & API).
* **Code Template**:
  ```java
  private boolean hasMageReputation() {
      // HOOKUP: mage_guild_rep
      return true;
  }
  ```

### 2. Corporate Reactor Boss Flag
* **ID**: `boss_reactor_cleared`
* **Target File**: [TownHallBlockEntity.java](file:///home/ammar/minecraft-modding-revamped/src/main/java/com/example/examplemod/block/entity/TownHallBlockEntity.java)
* **Anchor**: `// HOOKUP: boss_reactor_cleared`
* **Required System**: `03_Dungeon_Crawler/Combat_System.md` (Quest/Boss flag registry).
* **Code Template**:
  ```java
  private boolean isReactorBossCleared() {
      // HOOKUP: boss_reactor_cleared
      // Required system: boss_progression_flags
      return true;
  }
  ```

### 3. Colony Infrastructure Audit (Warehouse/Hut counts)
* **ID**: `infrastructure_building_audit`
* **Target File**: [TownHallBlockEntity.java](file:///home/ammar/minecraft-modding-revamped/src/main/java/com/example/examplemod/block/entity/TownHallBlockEntity.java)
* **Anchor**: `// HOOKUP: infrastructure_building_audit`
* **Required System**: `01_Colony_Simulation/03_Construction.md` (Colony Cache and building registration).
* **Code Template**:
  ```java
  private boolean passesInfrastructureAudit() {
      // HOOKUP: infrastructure_building_audit
      return true;
  }
  ```


---

## 🤖 Automation Protocol for Agents
When implementing a new feature:
1. Scan the [.agents/hookups.json](file:///home/ammar/minecraft-modding-revamped/.agents/hookups.json) file.
2. If the feature resolves a `required_system` listed in the JSON:
   - Navigate to `target_file`.
   - Locate the comment `// HOOKUP: <id>`.
   - Replace the stub logic with the real system call.
   - Update the status in `.agents/hookups.json` to `"resolved"`.
