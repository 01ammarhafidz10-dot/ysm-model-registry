package com.example.examplemod.features.colony.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.init.ItemInit;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) {
            return;
        }


        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) {
            return;
        }

        ItemStack main = player.getItemInHand(InteractionHand.MAIN_HAND);
        ItemStack off = player.getItemInHand(InteractionHand.OFF_HAND);
        ItemStack journal = null;

        if (main.getItem() == ItemInit.COLONY_JOURNAL.get()) {
            journal = main;
        } else if (off.getItem() == ItemInit.COLONY_JOURNAL.get()) {
            journal = off;
        }

        if (journal != null && journal.has(DataComponents.CUSTOM_DATA)) {
            CustomData customData = journal.get(DataComponents.CUSTOM_DATA);
            if (customData != null) {
                CompoundTag tag = customData.copyTag();
                if (tag.contains("X") && tag.contains("Y") && tag.contains("Z")) {
                    BlockPos origin = new BlockPos(tag.getInt("X"), tag.getInt("Y"), tag.getInt("Z"));
                    renderClaimGrid(event, origin);
                }
            }
        }
    }

    private static void renderClaimGrid(RenderLevelStageEvent event, BlockPos center) {
        Minecraft mc = Minecraft.getInstance();
        Vec3 projectedView = mc.gameRenderer.getMainCamera().getPosition();
        double px = projectedView.x;
        double py = projectedView.y;
        double pz = projectedView.z;

        // Colony claim bounds are 64 blocks radius (diameter 128)
        double minX = center.getX() - 64.0;
        double minZ = center.getZ() - 64.0;
        double maxX = center.getX() + 64.0;
        double maxZ = center.getZ() + 64.0;
        double minY = center.getY() - 16.0;
        double maxY = center.getY() + 32.0;

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        poseStack.translate(-px, -py, -pz);

        Tesselator tesselator = Tesselator.getInstance();
        
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        BufferBuilder bufferBuilder = tesselator.begin(VertexFormat.Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);

        // Neon Cyan grid colors (RGBA: 0.0, 1.0, 1.0, 0.8)
        float r = 0.0f;
        float g = 1.0f;
        float b = 1.0f;
        float a = 0.8f;

        // Render box pillars
        addCornerLine(bufferBuilder, poseStack, minX, minY, minZ, minX, maxY, minZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, minY, minZ, maxX, maxY, minZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, minX, minY, maxZ, minX, maxY, maxZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, minY, maxZ, maxX, maxY, maxZ, r, g, b, a);

        // Render top/bottom frames
        addCornerLine(bufferBuilder, poseStack, minX, minY, minZ, maxX, minY, minZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, minY, minZ, maxX, minY, maxZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, minY, maxZ, minX, minY, maxZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, minX, minY, maxZ, minX, minY, minZ, r, g, b, a);

        addCornerLine(bufferBuilder, poseStack, minX, maxY, minZ, maxX, maxY, minZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, maxY, minZ, maxX, maxY, maxZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, maxX, maxY, maxZ, minX, maxY, maxZ, r, g, b, a);
        addCornerLine(bufferBuilder, poseStack, minX, maxY, maxZ, minX, maxY, minZ, r, g, b, a);

        BufferUploader.drawWithShader(bufferBuilder.buildOrThrow());

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        poseStack.popPose();
    }

    private static void addCornerLine(BufferBuilder builder, PoseStack poseStack, double x1, double y1, double z1, double x2, double y2, double z2, float r, float g, float b, float a) {
        builder.addVertex(poseStack.last().pose(), (float)x1, (float)y1, (float)z1).setColor(r, g, b, a);
        builder.addVertex(poseStack.last().pose(), (float)x2, (float)y2, (float)z2).setColor(r, g, b, a);
    }
}
