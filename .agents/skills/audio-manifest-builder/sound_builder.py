import os
import json

sounds_dir = "src/main/resources/assets/examplemod/sounds"
manifest_path = "src/main/resources/assets/examplemod/sounds.json"

print("Scaffolding local audio asset registry...")
os.makedirs(sounds_dir, exist_ok=True)

found_sounds = [f[:-4] for f in os.listdir(sounds_dir) if f.endswith('.ogg')]
manifest_data = {}

if os.path.exists(manifest_path):
    try:
        with open(manifest_path, 'r') as r:
            manifest_data = json.load(r)
    except Exception:
        manifest_data = {}

for sound in found_sounds:
    if sound not in manifest_data:
        manifest_data[sound] = {
            "category": "master",
            "sounds": [f"examplemod:{sound}"]
        }

with open(manifest_path, 'w') as w:
    json.dump(manifest_data, w, indent=4)

print(f"Reconciliation complete. Synchronized {len(found_sounds)} sound file definitions.")
