package com.example.examplemod.features.colony.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.features.colony.CitizenEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CitizenModel extends GeoModel<CitizenEntity> {

    @Override
    public ResourceLocation getModelResource(CitizenEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "geo/entity/citizen_" + animatable.getSkinType() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CitizenEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "textures/entity/citizen/citizen_" + animatable.getSkinType() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(CitizenEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "animations/entity/citizen_" + animatable.getSkinType() + ".animation.json");
    }
}
