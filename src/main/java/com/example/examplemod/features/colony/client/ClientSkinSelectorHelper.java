package com.example.examplemod.features.colony.client;

import com.example.examplemod.features.colony.CitizenEntity;
import net.minecraft.client.Minecraft;

public class ClientSkinSelectorHelper {
    public static void openScreen(CitizenEntity citizen) {
        Minecraft.getInstance().setScreen(new SkinSelectorScreen(citizen));
    }
}
