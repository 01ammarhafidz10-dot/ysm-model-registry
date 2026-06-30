---
name: localization-handler
description: "Manages, updates, and formats asset localization JSON files (such as en_us.json), ensuring newly registered blocks, items, components, and subtitles receive proper string mappings without corrupting existing translation keys."
---
# Execution Protocols
* **Alphabetical Sorting:** Whenever new keys are appended to a language JSON file, the entire JSON structure must be re-sorted alphabetically by key to maintain cleanliness.
* **Validation Check:** Verify that the JSON file remains perfectly formed and free of trailing commas or syntax errors using a local validation or linting task before finalizing the write.
* **Suffix Compliance:** Ensure naming conventions map perfectly to registry keys (e.g., "block.examplemod.speed_block") rather than arbitrary strings.
