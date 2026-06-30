package com.example.examplemod.features.colony.client;

import com.example.examplemod.features.colony.CitizenEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CitizenRenderer extends GeoEntityRenderer<CitizenEntity> {

    public CitizenRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new CitizenModel());
        this.shadowRadius = 0.5F;
    }
}
