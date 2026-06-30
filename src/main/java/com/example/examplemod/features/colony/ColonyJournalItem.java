package com.example.examplemod.features.colony;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ColonyJournalItem extends Item {

    public ColonyJournalItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (level.getBlockState(pos).getBlock() instanceof TownHallBlock) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof TownHallBlockEntity townHall) {
                if (townHall.getColonyId() != null) {
                    CompoundTag tag = new CompoundTag();
                    tag.putUUID("ColonyId", townHall.getColonyId());
                    tag.putInt("X", pos.getX());
                    tag.putInt("Y", pos.getY());
                    tag.putInt("Z", pos.getZ());
                    stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
                    if (player != null) {
                        player.sendSystemMessage(Component.literal("§aSuccessfully bound journal to colony!§r"));
                    }
                    return InteractionResult.SUCCESS;
                } else {
                    if (player != null) {
                        player.sendSystemMessage(Component.literal("§cStart the colony first before binding the journal!§r"));
                    }
                    return InteractionResult.FAIL;
                }
            }
        }
        return super.useOn(context);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.has(DataComponents.CUSTOM_DATA)) {
            CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
            if (customData != null) {
                CompoundTag tag = customData.copyTag();
                if (tag.contains("ColonyId") && tag.contains("X") && tag.contains("Y") && tag.contains("Z")) {
                    BlockPos boundPos = new BlockPos(tag.getInt("X"), tag.getInt("Y"), tag.getInt("Z"));
                    if (!level.isClientSide()) {
                        BlockEntity be = level.getBlockEntity(boundPos);
                        if (be instanceof TownHallBlockEntity townHall && player instanceof ServerPlayer serverPlayer) {
                            townHall.openMenu(serverPlayer);
                        } else {
                            player.sendSystemMessage(Component.literal("§cBound Town Hall block not found at coordinate!§r"));
                        }
                    }
                    return InteractionResultHolder.success(stack);
                }
            }
        }
        if (level.isClientSide()) {
            player.displayClientMessage(Component.literal("Not binded to a colony (right click Town Hall)"), true);
        }
        return InteractionResultHolder.pass(stack);
    }
}
