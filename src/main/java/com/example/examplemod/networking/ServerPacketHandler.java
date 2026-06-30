package com.example.examplemod.networking;

import com.example.examplemod.features.colony.ColonyCache;
import com.example.examplemod.features.colony.TownHallBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ServerPacketHandler {

    public static void handleStartColony(StartColonyPacket packet, ServerPlayer player) {
        BlockPos pos = packet.pos();
        if (ColonyCache.isPositionWithinAnyColony(pos, null)) {
            player.sendSystemMessage(Component.literal("§cCannot start colony here: too close to an existing colony!§r"));
            return;
        }

        BlockEntity be = player.serverLevel().getBlockEntity(pos);
        if (be instanceof TownHallBlockEntity townHall) {
            townHall.startColony(player);
        }
    }

    public static void handleRemoveColony(RemoveColonyPacket packet, ServerPlayer player) {
        BlockPos pos = packet.pos();
        BlockEntity be = player.serverLevel().getBlockEntity(pos);
        if (be instanceof TownHallBlockEntity townHall) {
            townHall.removeColony(player);
        }
    }

    public static void handleChangeSkin(ChangeCitizenSkinPacket packet, ServerPlayer player) {
        net.minecraft.world.entity.Entity entity = player.serverLevel().getEntity(packet.citizenUuid());
        if (entity instanceof com.example.examplemod.features.colony.CitizenEntity citizen) {
            citizen.setSkinType(packet.selectedSkin());

            java.util.UUID colonyId = citizen.getColonyId();
            if (colonyId != null) {
                com.example.examplemod.features.colony.ColonySavedData savedData = com.example.examplemod.features.colony.ColonySavedData.get(player.serverLevel());
                com.example.examplemod.features.colony.CitizenRecord oldRecord = savedData.getCitizen(citizen.getUUID());
                if (oldRecord != null) {
                    com.example.examplemod.features.colony.CitizenRecord newRecord = new com.example.examplemod.features.colony.CitizenRecord(
                            oldRecord.uuid(),
                            oldRecord.colonyId(),
                            oldRecord.name(),
                            oldRecord.job(),
                            oldRecord.homePos(),
                            oldRecord.strength(),
                            oldRecord.intelligence(),
                            oldRecord.dexterity(),
                            packet.selectedSkin()
                    );
                    savedData.registerCitizen(newRecord);
                }
            }
            player.sendSystemMessage(Component.literal("§aCitizen skin updated successfully!§r"));
        }
    }
}
