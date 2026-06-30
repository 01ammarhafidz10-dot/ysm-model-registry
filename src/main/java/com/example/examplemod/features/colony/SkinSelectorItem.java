package com.example.examplemod.features.colony;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class SkinSelectorItem extends Item {
    public SkinSelectorItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (target instanceof CitizenEntity citizen) {
            if (target.level().isClientSide()) {
                com.example.examplemod.features.colony.client.ClientSkinSelectorHelper.openScreen(citizen);
            }
            return InteractionResult.sidedSuccess(target.level().isClientSide());
        }
        return InteractionResult.PASS;
    }
}
