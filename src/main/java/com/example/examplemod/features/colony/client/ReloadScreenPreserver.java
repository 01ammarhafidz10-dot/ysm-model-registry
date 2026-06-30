package com.example.examplemod.features.colony.client;

import com.example.examplemod.features.colony.CitizenEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;

@EventBusSubscriber(modid = com.example.examplemod.ExampleMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ReloadScreenPreserver extends SimplePreparableReloadListener<Void> {
    private static final ReloadScreenPreserver INSTANCE = new ReloadScreenPreserver();
    
    private static volatile boolean isSkinReloadActive = false;
    private static CitizenEntity editingCitizen = null;

    private ReloadScreenPreserver() {}

    public static void prepareForReload(CitizenEntity citizen) {
        isSkinReloadActive = true;
        editingCitizen = citizen;
    }

    @SubscribeEvent
    public static void onRegisterReloadListener(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(INSTANCE);
    }

    @Override
    protected Void prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
        return null;
    }

    @Override
    protected void apply(Void object, ResourceManager resourceManager, ProfilerFiller profiler) {
        if (isSkinReloadActive && editingCitizen != null) {
            isSkinReloadActive = false;
            CitizenEntity citizen = editingCitizen;
            editingCitizen = null;
            Minecraft.getInstance().execute(() -> {
                Minecraft.getInstance().setScreen(new SkinSelectorScreen(citizen));
            });
        }
    }
}
