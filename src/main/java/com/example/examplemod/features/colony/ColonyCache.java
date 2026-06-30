package com.example.examplemod.features.colony;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.init.PacketInit.ColonySyncPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class ColonyCache {

    private static final Map<UUID, ColonyData> CACHE = new ConcurrentHashMap<>();

    public record ColonyData(BlockPos pos, int tier) {}

    public static boolean isPositionWithinAnyColony(BlockPos pos, @org.jetbrains.annotations.Nullable UUID excludeColonyId) {
        for (Map.Entry<UUID, ColonyData> entry : CACHE.entrySet()) {
            if (excludeColonyId != null && entry.getKey().equals(excludeColonyId)) {
                continue;
            }
            double dist = Math.sqrt(pos.distSqr(entry.getValue().pos()));
            if (dist < 64.0) { // 4 chunks (64 blocks) border radius
                return true;
            }
        }
        return false;
    }

    public static void update(UUID colonyId, BlockPos pos, int tier) {

        CACHE.put(colonyId, new ColonyData(pos, tier));
    }

    public static ColonyData get(UUID colonyId) {
        return CACHE.get(colonyId);
    }

    public static void remove(UUID colonyId) {
        CACHE.remove(colonyId);
    }

    public static void sendSyncPacket(ServerPlayer player, TownHallBlockEntity blockEntity) {
        UUID cid = blockEntity.getColonyId() == null ? new UUID(0, 0) : blockEntity.getColonyId();
        ColonySyncPacket packet = new ColonySyncPacket(
                cid,
                blockEntity.getColonyName(),
                player.getUUID(), // Temporary owner mapping for testing
                blockEntity.getTier()
        );
        PacketDistributor.sendToPlayer(player, packet);
    }


    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        ExampleMod.LOGGER.info("Seeding Colony cache from world data directory.");
        // Seed code goes here (loaded from ColonyClaimRegistry)
        CACHE.clear();
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        ExampleMod.LOGGER.info("Flushing Colony cache allocations cleanly on shutdown.");
        CACHE.clear();
    }

    @SubscribeEvent
    public static void onBlockBreak(net.neoforged.neoforge.event.level.BlockEvent.BreakEvent event) {
        net.minecraft.world.level.LevelAccessor level = event.getLevel();
        if (level instanceof net.minecraft.world.level.Level realLevel && !realLevel.isClientSide()) {
            BlockPos pos = event.getPos();
            net.minecraft.world.level.block.entity.BlockEntity be = realLevel.getBlockEntity(pos);
            if (be instanceof TownHallBlockEntity townHall) {
                if (townHall.getColonyId() != null && !townHall.isDemolishing()) {
                    event.setCanceled(true);
                    event.getPlayer().sendSystemMessage(net.minecraft.network.chat.Component.literal("§cThis building can only be removed via the GUI.§r"));
                }
            }
        }
    }
}

