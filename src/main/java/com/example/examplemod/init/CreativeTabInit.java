package com.example.examplemod.init;

import com.example.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabInit {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExampleMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MOD_TAB = CREATIVE_MODE_TABS.register("examplemod_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.examplemod"))
            .icon(() -> ItemInit.TOWN_HALL_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ItemInit.TOWN_HALL_ITEM.get());
                output.accept(ItemInit.COLONY_JOURNAL.get());
                output.accept(ItemInit.SKIN_SELECTOR.get());
            }).build());
}

