# HUD & Client UI Overlays

The client-side interface features a **Stylized Anime HUD Overlay** to display active RPG stats, player levels, and real-time colony metrics without cluttering the screen.

---

## 🖥️ 1. HUD Layout Elements

### A. The Mana Arc (Hotbar Flank)
* **Visuals**: A curved, glowing cyan meter flanking the hotbar on the right side (balancing the vanilla Health/Food indicators).
* **Behavior**:
  - The arc drains dynamically as the player casts weapon skills.
  - Features a subtle "pulsing" animation when at 100% capacity and a warning shake when trying to cast with insufficient mana.

### B. The RPG Level Badge
* **Visuals**: A circular runic badge positioned at the bottom-center (just above the XP bar).
* **Behavior**: Displays the player's current RPG character level. The runic border glows when you have unallocated Stat Points.

### C. Collapsible Colony Status Widget
* **Visuals**: A sleek, semi-transparent side panel on the right margin of the screen.
* **Toggles**: Pressing a hotkey (Default: `H`) collapses or expands the panel.
* **Data Fields**:
  - **Colony Name**: Name of your settlement.
  - **Population Status**: Active/Max citizens (e.g. `👥 12 / 20`).
  - **Refinery & Power Grid**: Total stored energy (e.g. `⚡ 45k / 100k FE`).
  - **Fluid Mana Reservoir**: Total stored mana (e.g. `🧪 250 / 1000 mB`).
  - **Active Warnings**: Alerts flagged by the request queue (e.g. `⚠️ Raids Tonight!`, `⚠️ Blacksmith lacks Steel`).

---

## 🛠️ 2. Client Rendering Engine (NeoForge)
* **Overlay Events**: Overlays are registered using NeoForge's `RegisterGuiOverlaysEvent`.
* **Render Layers**:
  - The UI uses custom textures loaded from `assets/modid/textures/gui/hud.png`.
  - Layout offsets are calculated dynamically relative to the window width/height to support various monitor resolutions.
  - Hides or shifts vanilla HUD elements (like the mount health bar or armor bars) to prevent visual overlapping.
