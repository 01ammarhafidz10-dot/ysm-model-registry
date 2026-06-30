## 2026-06-28T18:14:07Z
You are a Worker subagent assigned to perform the Asset & Resource Integrity Verification (R2) of the `minecraft-modding-revamped` workspace.
Working directory: `/home/ammar/minecraft-modding-revamped/`
Domain skills:
- `/home/ammar/minecraft-modding-revamped/.agents/skills/localization-handler/`
- `/home/ammar/minecraft-modding-revamped/.agents/skills/audio-manifest-builder/`
- `/home/ammar/minecraft-modding-revamped/.agents/skills/tag-management/`

Task:
1. Scan the language file at `/home/ammar/minecraft-modding-revamped/src/main/resources/assets/examplemod/lang/en_us.json` for syntax correctness, alphabetical sorting of keys, suffix compliance, and whether all elements registered in `ExampleMod.java` (`example_block`, `example_item`, `example_tab`) are translated.
2. Check the sounds directory (`src/main/resources/assets/examplemod/sounds`). See what audio files exist (if any), check if `/home/ammar/minecraft-modding-revamped/src/main/resources/assets/examplemod/sounds.json` exists, and run/evaluate the `sound_builder.py` script from the `audio-manifest-builder` skill if there are sound assets to reconcile.
3. Check for the existence of models, blockstates, and texture files associated with `example_block` and `example_item` under `/home/ammar/minecraft-modding-revamped/src/main/resources/assets/examplemod/`. Identify any missing files or directories.
4. Scan the workspace for block, item, and fluid tag data files in the `data/` folder (such as `data/minecraft/tags/` or `data/neoforge/tags/`). Audit them for correct namespaces, replace flag integrity, and Datagen compliance.
5. Compile a detailed report of your findings, documenting any missing files, syntax issues, or errors. Save the report at `/home/ammar/minecraft-modding-revamped/.agents/worker_r2_handoff.md`.
