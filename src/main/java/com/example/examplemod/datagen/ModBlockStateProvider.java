package com.example.examplemod.datagen;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.init.BlockInit;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ExampleMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ResourceLocation bottom = modLoc("block/town_hall_bottom");
        ResourceLocation top = modLoc("block/town_hall_top");
        ResourceLocation side = modLoc("block/town_hall_side");

        // Build a detailed 3D pedestal console model instead of a generic cube
        BlockModelBuilder model = models().getBuilder("block/town_hall")
                .texture("particle", side)
                .texture("bottom", bottom)
                .texture("top", top)
                .texture("side", side);

        // 1. Pedestal Column Base (centered, 8x12x8 pillar)
        model.element()
                .from(4.0F, 0.0F, 4.0F)
                .to(12.0F, 12.0F, 12.0F)
                .face(Direction.DOWN).texture("#bottom").end()
                .face(Direction.UP).texture("#side").end()
                .face(Direction.NORTH).texture("#side").end()
                .face(Direction.SOUTH).texture("#side").end()
                .face(Direction.EAST).texture("#side").end()
                .face(Direction.WEST).texture("#side").end()
                .end();

        // 2. Slanted Top Console (wider display panel, 12x3x12)
        model.element()
                .from(2.0F, 12.0F, 2.0F)
                .to(14.0F, 15.0F, 14.0F)
                .face(Direction.DOWN).texture("#side").end()
                .face(Direction.UP).texture("#top").end()
                .face(Direction.NORTH).texture("#side").end()
                .face(Direction.SOUTH).texture("#side").end()
                .face(Direction.EAST).texture("#side").end()
                .face(Direction.WEST).texture("#side").end()
                .end();

        simpleBlock(BlockInit.TOWN_HALL.get(), model);
        simpleBlockItem(BlockInit.TOWN_HALL.get(), model);
    }
}
