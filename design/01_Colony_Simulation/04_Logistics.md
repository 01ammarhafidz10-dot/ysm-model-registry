# Colony Logistics & Request Queues

Logistics is managed by Courier NPCs who route items between decentralized workstation chests, a central Warehouse, and a recursive crafting request queue.

---

## 📦 1. Central Warehouse
The Warehouse acts as the primary inventory hub of the colony.
* **Storage Racks**: Multi-inventory block units that can hold large volumes of items.
* **Access Priority**: Multiple Couriers can access the Warehouse simultaneously to search for, retrieve, or store items.

---

## 💼 2. Workstation Huts
Each colony job hut (Miner, Lumberjack, Blacksmith, Farmer) features a workstation chest divided into two sections:
* **Input Inventory**: Holds tools, fuel, and raw materials needed for the worker's job. Couriers deposit items here.
* **Output Inventory**: Holds finished items produced by the worker (e.g. cobblestone, logs, wheat). Couriers collect items from here.

---

## 🏃 3. Courier AI Routines
Couriers act as the "network cables" of the colony. Their task priority loop is:
1. **Fulfill Urgent Requests**: Deliver tools/materials requested by active workers.
2. **Collect Outputs**: Visit worker huts and empty their output chests into the Warehouse.
3. **Restock Huts**: Deliver raw materials or fuel to keep production running.

---

## 📋 4. Recursive Request Queue
When a worker NPC lacks a necessary tool (e.g. Miner's pickaxe breaks) or a crafting material, a request is pushed to the central queue. The system resolves requests recursively:

```mermaid
graph TD
    Worker["Miner Pickaxe Breaks"] --> Req["Log Request: Iron Pickaxe"]
    Req --> CheckWarehouse{"Is Iron Pickaxe in Warehouse?"}
    
    CheckWarehouse -- "Yes" --> CourierDeliver["Assign Courier to deliver Pickaxe"]
    CourierDeliver --> Resolve["Request Resolved"]
    
    CheckWarehouse -- "No" --> CheckCraft{"Is Blacksmith Hut active?"}
    CheckCraft -- "Yes" --> BlacksmithJob["Create Blacksmith Crafting Job"]
    BlacksmithJob --> CheckMaterials{"Are Iron Ingots & Sticks in Warehouse?"}
    
    CheckMaterials -- "Yes" --> DeliverMat["Courier delivers materials to Blacksmith"]
    DeliverMat --> Craft["Blacksmith crafts Pickaxe"]
    Craft --> CourierDeliver
    
    CheckMaterials -- "No" --> SubReq["Trigger Sub-request for Iron/Sticks"]
    SubReq --> Req
    
    CheckCraft -- "No" --> HUDAlert["Flag request on Player HUD Clipboard"]
    HUDAlert --> PlayerSolve["Player manually places item in chest"]
    PlayerSolve --> Resolve
```
