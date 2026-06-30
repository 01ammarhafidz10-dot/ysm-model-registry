---
name: tag-management
description: "Generates and modifies block, item, and fluid tag data files within the 'data/minecraft/tags/' and 'data/neoforge/tags/' namespaces to ensure proper tool tiers, block behaviors, and cross-mod compatibility."
---
# Execution Protocols
* **Namespace Awareness:** Explicitly separate tags into the correct domain namespace folder ('minecraft' for vanilla behavior hooks, 'neoforge' for common multi-mod item groups).
* **DataGen First:** Prioritize using DataGen providers to register tags programmatically. Only fallback to direct JSON manipulation if explicit provider infrastructure is unavailable.
* **Replace Flag Integrity:** Ensure the 'replace' boolean flag inside the tag JSON file is strictly set to false unless you are explicitly trying to overwrite a vanilla tag setup completely.
