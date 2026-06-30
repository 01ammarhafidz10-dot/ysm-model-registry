package com.example.examplemod.init;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.features.colony.TownHallMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MenuInit {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, ExampleMod.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<TownHallMenu>> TOWN_HALL_MENU = MENUS.register("town_hall",
            () -> IMenuTypeExtension.create((windowId, inv, data) -> new TownHallMenu(windowId, inv, data.readBlockPos())));
}
