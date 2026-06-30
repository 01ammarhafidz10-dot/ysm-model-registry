---
name: audio-manifest-builder
description: "Scans the local mod assets sounds folder, validates audio properties, and programmatically compiles or appends missing entry maps inside the client sounds.json catalog file."
---
# Execution Protocols
* **Binary Delegation:** Trigger asset reconciliation loops by executing the companion file: `python3 .agents/skills/audio-manifest-builder/sound_builder.py`.
* **Validation Enforcement:** Ensure the validation script surfaces a direct warning if it registers multi-channel stereo files inside non-ambient gameplay subfolders.
