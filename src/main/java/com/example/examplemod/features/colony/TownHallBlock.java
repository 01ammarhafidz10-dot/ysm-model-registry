package com.example.examplemod.features.colony;

import com.mojang.serialization.MapCodec;
import com.example.examplemod.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class TownHallBlock extends BaseEntityBlock {

    public static final MapCodec<TownHallBlock> CODEC = simpleCodec(TownHallBlock::new);

    public TownHallBlock(BlockBehaviour.Properties properties) {
        super(properties.noOcclusion());
    }


    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        // Direct override of the BaseEntityBlock RenderShape.INVISIBLE constraint
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TownHallBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> type) {
        return createTickerHelper(type, BlockInit.TOWN_HALL_ENTITY.get(), (lvl, pos, st, blockEntity) -> {
            if (!lvl.isClientSide() && lvl instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                blockEntity.tick(serverLevel);
            }
        });
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {

        if (!level.isClientSide) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof TownHallBlockEntity townHall) {
                townHall.openMenu(player);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide()) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof TownHallBlockEntity townHall) {
                if (townHall.getColonyId() != null && !townHall.isDemolishing()) {
                    player.sendSystemMessage(net.minecraft.network.chat.Component.literal("§cThis building can only be removed via the GUI.§r"));
                    net.minecraft.nbt.CompoundTag tag = be.saveWithFullMetadata(level.registryAccess());
                    level.setBlock(pos, state, 3);
                    BlockEntity newBe = level.getBlockEntity(pos);
                    if (newBe != null) {
                        newBe.loadWithComponents(tag, level.registryAccess());
                    }
                }
            }
        }
        return super.playerWillDestroy(level, pos, state, player);
    }
}
