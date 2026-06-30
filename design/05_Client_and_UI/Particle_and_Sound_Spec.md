# Particle & Sound Specification

This document details the client-side audio-visual specifications to deliver high-impact, anime-style combat visuals and a hybrid synth-orchestral soundscape.

---

## 🎨 1. High-Contrast Particle Specification (Anime-Style)
All custom particles are registered using NeoForge 1.21.1's `ParticleType` and `ParticleProvider` registries, completely bypassing native voxel geometry.

### A. Aesthetic Guidelines
* **Flat Cel-Shaded Textures**: Particles use 2D vector-like textures that emulate hand-drawn illustrations rather than standard pixelated boxes.
* **Shape Catalog**:
  - *Slash Crescent*: Curving, crescent-shaped blade sweep lines.
  - *Impact Ring*: Concentric rings that expand rapidly from hit impact zones.
  - *Geometric Ring Burst*: Circular bursts of sharp, geometric polygons.
* **Emissive Glow Rendering**: Custom shaders render particles as **light-emitting (glow in the dark)**. They ignore ambient world lighting, maintaining full brightness inside dark dungeons or at night.
* **High-Saturation Colors**: Restricts particle palettes to high-saturation colors (such as glowing cyan for mana, electric violet for lightning, and neon orange for fire) to maximize visual contrast against dark medieval terrain.

### B. Motion Physics
* **Non-Standard Dynamics**: Particles do not follow realistic gravitational curves. Instead, they use linear velocity falloff, sudden deceleration, and fast rotational spin to simulate cartoon/anime motion.
* **Readability**: While respecting solid block occlusion, the visual layer "pops forward" in rendering passes to guarantee high legibility during hectic combat.

---

## 🔊 2. Synth-Orchestral Sound Design
Sound events mix traditional fantasy orchestral instruments with futuristic electronic synthesizer effects.

### A. Combat Sound Events
* **Melee Weapon Swings**: Positional, high-frequency "swoosh" synth sweeps that change pitch based on attack speed components.
* **Elemental Casts**:
  - *Fire*: Low-end bass rumble layered with crackling energy.
  - *Lightning*: Sharp, electric "zap" transients with digital delay tails.
* **Impact Strikes**: Heavy, punchy bass hits that clip slightly on critical strikes to enhance impact feedback.

### B. Colony Sound Events
* **Industrial Hums**: Ambient, low-frequency mechanical humming around active refineries and power generators.
* **Raid Alarms**: Klaxon sirens and warning horns layered with orchestral strings that trigger when the colony enters the alert phase.
