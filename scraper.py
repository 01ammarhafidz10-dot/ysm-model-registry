import urllib.request
import json
import os
import re

url = "https://api.github.com/repos/Elaina69/Yes-Steve-Model-Repo/git/trees/main?recursive=1"
req = urllib.request.Request(
    url,
    headers={'User-Agent': 'Mozilla/5.0'}
)

try:
    with urllib.request.urlopen(req) as response:
        data = json.loads(response.read().decode('utf-8'))
except Exception as e:
    print(f"Error fetching repo tree: {e}")
    exit(1)

tree = data.get("tree", [])

# Find all zip files and compile their paths
zips = []
images = {} # key: dir_path/base_name_lowercase -> full path

for entry in tree:
    path = entry.get("path", "")
    type_ = entry.get("type", "")
    if type_ == "blob":
        if path.endswith(".zip"):
            zips.append(path)
        elif path.lower().endswith((".png", ".jpg", ".jpeg", ".gif")):
            dir_name = os.path.dirname(path)
            base_name = os.path.splitext(os.path.basename(path))[0].lower()
            images[f"{dir_name}/{base_name}"] = path
def sanitize_id(id_str):
    sanitized = id_str.lower().replace(" ", "_")
    sanitized = re.sub(r'[^a-z0-9_.-]', '', sanitized)
    sanitized = re.sub(r'_+', '_', sanitized)
    return sanitized.strip('_')

# Construct the registry entries
registry = []
for zip_path in zips:
    dir_name = os.path.dirname(zip_path)
    base_name = os.path.splitext(os.path.basename(zip_path))[0]
    
    # Category is the first folder name, remove leading underscore
    parts = zip_path.split("/")
    category = "Uncategorized"
    if len(parts) > 1:
        category = parts[0].strip("_")
        
    # Find matching image
    img_key = f"{dir_name}/{base_name.lower()}"
    preview_path = images.get(img_key)
    
    zip_url = f"https://raw.githubusercontent.com/Elaina69/Yes-Steve-Model-Repo/main/{zip_path}"
    preview_url = ""
    if preview_path:
        preview_url = f"https://raw.githubusercontent.com/Elaina69/Yes-Steve-Model-Repo/main/{preview_path}"
        
    registry.append({
        "id": sanitize_id(base_name),
        "name": base_name,
        "category": category,
        "zip_url": zip_url,
        "preview_url": preview_url
    })

# Write registry to json
with open("skins_registry.json", "w", encoding="utf-8") as f:
    json.dump(registry, f, indent=4, ensure_ascii=False)

print(f"Scraped {len(registry)} skins successfully.")
