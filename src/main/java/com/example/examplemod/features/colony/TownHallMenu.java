package com.example.examplemod.features.colony;

import com.example.examplemod.init.BlockInit;
import com.example.examplemod.init.MenuInit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;

public class TownHallMenu extends AbstractContainerMenu {

    private final BlockPos pos;

    public TownHallMenu(int containerId, Inventory playerInventory, BlockPos pos) {
        super(MenuInit.TOWN_HALL_MENU.get(), containerId);
        this.pos = pos;
    }

    public BlockPos getBlockPos() {
        return this.pos;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(player.level(), this.pos), player, BlockInit.TOWN_HALL.get());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        // No slots in the Town Hall GUI to shift items, returns empty stack
        return ItemStack.EMPTY;
    }
}
