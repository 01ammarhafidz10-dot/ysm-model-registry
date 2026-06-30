package com.example.examplemod.datagen;

import com.example.examplemod.init.BlockInit;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Collections;
import java.util.Set;

public class ModLootTableProvider extends BlockLootSubProvider {

    protected ModLootTableProvider(HolderLookup.Provider lookupProvider) {
        super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags(), lookupProvider);
    }

    @Override
    protected void generate() {
        // Town Hall drops itself when broken
        dropSelf(BlockInit.TOWN_HALL.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BlockInit.BLOCKS.getEntries().stream().map(holder -> (Block) holder.get())::iterator;
    }
}
