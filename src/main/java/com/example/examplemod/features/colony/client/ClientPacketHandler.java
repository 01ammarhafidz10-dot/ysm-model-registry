package com.example.examplemod.features.colony.client;

import com.example.examplemod.init.PacketInit.ColonySyncPacket;
import net.minecraft.client.Minecraft;

public class ClientPacketHandler {

    public static void handle(ColonySyncPacket packet) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof TownHallScreen screen) {
            screen.updateColonyData(
                    packet.colonyId(),
                    packet.colonyName(),
                    packet.ownerId(),
                    packet.tier()
            );
        }
    }

    public static void handleRoster(com.example.examplemod.networking.RosterSyncPacket packet) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof TownHallScreen screen) {
            screen.updateRosterData(packet.roster());
        }
    }
}

