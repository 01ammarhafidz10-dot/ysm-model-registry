package com.example.examplemod.init;

import com.example.examplemod.ExampleMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemInit {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ExampleMod.MODID);

    public static final DeferredItem<BlockItem> TOWN_HALL_ITEM = ITEMS.registerSimpleBlockItem("town_hall", BlockInit.TOWN_HALL);

    public static final DeferredItem<com.example.examplemod.features.colony.ColonyJournalItem> COLONY_JOURNAL = ITEMS.registerItem(
            "colony_journal",
            com.example.examplemod.features.colony.ColonyJournalItem::new
    );

    public static final DeferredItem<com.example.examplemod.features.colony.SkinSelectorItem> SKIN_SELECTOR = ITEMS.registerItem(
            "skin_selector",
            com.example.examplemod.features.colony.SkinSelectorItem::new
    );
}

