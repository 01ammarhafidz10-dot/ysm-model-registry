package com.example.examplemod.features.colony.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.features.colony.TownHallMenu;
import com.example.examplemod.features.colony.CitizenRecord;
import net.minecraft.client.gui.GuiGraphics;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;

import java.util.UUID;

public class TownHallScreen extends AbstractContainerScreen<TownHallMenu> {

    private static final ResourceLocation BOOK_TEXTURE = ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "textures/gui/town_hall_gui.png");

    private UUID colonyId;
    private String colonyName = "Loading...";
    private UUID ownerId;
    private int tier = 1;
    
    private java.util.List<CitizenRecord> roster = new java.util.ArrayList<>();
    
    private int activeTab = 0; // 0 = Home, 1 = Upgrades, 2 = Permissions
    private Button upgradeButton;
    private Button startColonyButton;
    private Button removeColonyButton;

    public TownHallScreen(TownHallMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 256;
        this.imageHeight = 256;
    }

    public void updateColonyData(UUID colonyId, String name, UUID ownerId, int tier) {
        this.colonyId = (colonyId != null && colonyId.getMostSignificantBits() == 0 && colonyId.getLeastSignificantBits() == 0) ? null : colonyId;
        this.colonyName = name;
        this.ownerId = ownerId;
        this.tier = tier;
    }

    public void updateRosterData(java.util.List<CitizenRecord> roster) {
        this.roster = roster;
    }


    private static class InvisibleButton extends Button {
        public InvisibleButton(int x, int y, int width, int height, OnPress onPress) {
            super(x, y, width, height, Component.empty(), onPress, DEFAULT_NARRATION);
        }

        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            // Do not render the grey button box to remain transparent
        }
    }

    @Override
    protected void init() {
        super.init();
        
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // 1. Transparent Clickable Ribbon Tab Button overlays (using our custom InvisibleButton)
        addRenderableWidget(new InvisibleButton(x + 0, y + 35, 14, 20, b -> this.activeTab = 0));
        addRenderableWidget(new InvisibleButton(x + 0, y + 65, 14, 20, b -> this.activeTab = 1));
        addRenderableWidget(new InvisibleButton(x + 0, y + 95, 14, 20, b -> this.activeTab = 2));

        // 2. Functional Tier Upgrade Button (positioned on the right page)
        this.upgradeButton = addRenderableWidget(Button.builder(Component.literal("UPGRADE"), b -> requestUpgrade())
                .bounds(x + 144, y + 115, 80, 20).build());

        // 3. Start Colony Button
        this.startColonyButton = addRenderableWidget(Button.builder(Component.literal("START COLONY"), b -> startColony())
                .bounds(x + 144, y + 120, 80, 20).build());

        // 4. Remove Building Button
        this.removeColonyButton = addRenderableWidget(Button.builder(Component.literal("REMOVE"), b -> removeColony())
                .bounds(x + 144, y + 145, 80, 20).build());
    }

    private void startColony() {
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.connection.send(new com.example.examplemod.networking.StartColonyPacket(this.menu.getBlockPos()));
            this.onClose();
        }
    }

    private void removeColony() {
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.connection.send(new com.example.examplemod.networking.RemoveColonyPacket(this.menu.getBlockPos()));
            this.onClose();
        }
    }

    private void requestUpgrade() {
        if (this.minecraft != null && this.minecraft.player != null) {
            this.minecraft.player.connection.sendUnsignedCommand("say Requesting Colony Upgrade to Tier " + (this.tier + 1));
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        boolean hasColony = (this.colonyId != null);
        if (this.startColonyButton != null) {
            this.startColonyButton.visible = !hasColony;
            this.startColonyButton.active = !hasColony;
        }
        if (this.upgradeButton != null) {
            this.upgradeButton.visible = (hasColony && this.activeTab == 1);
            this.upgradeButton.active = (hasColony && this.activeTab == 1 && this.tier < 5);
        }
        if (this.removeColonyButton != null) {
            this.removeColonyButton.visible = (hasColony && this.activeTab == 1);
            this.removeColonyButton.active = hasColony;
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);

        // Custom hovering tab tooltips for ribbon tabs
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        if (mouseX >= x + 0 && mouseX < x + 14) {
            if (mouseY >= y + 35 && mouseY < y + 55) {
                guiGraphics.renderTooltip(this.font, Component.literal("Colony Roster & Home"), mouseX, mouseY);
            } else if (mouseY >= y + 65 && mouseY < y + 85) {
                guiGraphics.renderTooltip(this.font, Component.literal("Monumental Upgrades"), mouseX, mouseY);
            } else if (mouseY >= y + 95 && mouseY < y + 115) {
                guiGraphics.renderTooltip(this.font, Component.literal("Territory Permissions"), mouseX, mouseY);
            }
        }
    }

    @Override
         protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        guiGraphics.blit(BOOK_TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        
        // Translate coordinates to screen-relative coordinates for rendering inside standard book layout
        int localX = 0;
        int localY = 0;
        
        if (this.activeTab == 0) {
            renderHomeTab(guiGraphics, localX, localY);
        } else if (this.activeTab == 1) {
            renderUpgradesTab(guiGraphics, localX, localY);
        } else if (this.activeTab == 2) {
            renderPermissionsTab(guiGraphics, localX, localY);
        }
    }

    private int drawWrappedString(GuiGraphics guiGraphics, Component text, int startX, int startY, int maxWidth, int color) {
        int lineY = startY;
        for (FormattedCharSequence line : this.font.split(text, maxWidth)) {
            guiGraphics.drawString(this.font, line, startX, lineY, color, false);
            lineY += this.font.lineHeight + 2;
        }
        return lineY; // Return updated Y coordinate for clean dynamic vertical stacking
    }

    private void renderHomeTab(GuiGraphics guiGraphics, int x, int y) {
        if (this.colonyId == null) {
            guiGraphics.drawString(this.font, Component.literal("ESTABLISH COLONY"), x + 20, y + 30, 0xFF402815, false);
            drawWrappedString(guiGraphics, Component.literal("Welcome, pioneer! Place your Town Hall block and establish your colony boundary. To begin your journey, click the button on the next page."), x + 20, y + 55, 96, 0xFF4B382A);
            
            guiGraphics.drawString(this.font, Component.literal("COLONY SETUP"), x + 144, y + 30, 0xFF402815, false);
            drawWrappedString(guiGraphics, Component.literal("Establish the colony core to spawn your initial citizens and secure the claimed chunk perimeter."), x + 138, y + 55, 96, 0xFF4B382A);
            return;
        }

        // Left Page: Colony Stats
        guiGraphics.drawString(this.font, Component.literal("COLONY HOME"), x + 20, y + 30, 0xFF402815, false);
        
        int currentY = y + 55;
        currentY = drawWrappedString(guiGraphics, Component.literal("Name: " + this.colonyName), x + 20, currentY, 96, 0xFF4B382A) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("Tier: Level " + this.tier), x + 20, currentY, 96, 0xFF8F6D22) + 2;
        if (this.colonyId != null) {
            String shortId = this.colonyId.toString().substring(0, 8);
            currentY = drawWrappedString(guiGraphics, Component.literal("ID: #" + shortId), x + 20, currentY, 96, 0xFF7A685B) + 2;
        }
        currentY = drawWrappedString(guiGraphics, Component.literal("Power: 0 / 10k FE"), x + 20, currentY, 96, 0xFF355E3B) + 2;
        drawWrappedString(guiGraphics, Component.literal("Mana: 0 / 100 mB"), x + 20, currentY, 96, 0xFF104E5B);

        // Right Page: Citizen Roster
        guiGraphics.drawString(this.font, Component.literal("CITIZEN ROSTER"), x + 144, y + 30, 0xFF402815, false);
        
        currentY = y + 55;
        if (this.roster == null || this.roster.isEmpty()) {
            currentY = drawWrappedString(guiGraphics, Component.literal("No citizens in colony."), x + 138, currentY, 96, 0xFF7A685B) + 2;
        } else {
            for (com.example.examplemod.features.colony.CitizenRecord citizen : this.roster) {
                int level = (citizen.strength() + citizen.intelligence() + citizen.dexterity()) / 3;
                String info = "• " + citizen.name() + " (" + citizen.job() + " Lvl " + level + ")";
                currentY = drawWrappedString(guiGraphics, Component.literal(info), x + 138, currentY, 96, 0xFF4B382A) + 2;
            }
        }
        drawWrappedString(guiGraphics, Component.literal("Population: " + (this.roster == null ? 0 : this.roster.size()) + " / 3"), x + 138, currentY, 96, 0xFF7A685B);
    }

    private void renderUpgradesTab(GuiGraphics guiGraphics, int x, int y) {
        // Left Page: Upgrades Gating Requirements Checklist
        guiGraphics.drawString(this.font, Component.literal("UPGRADE GATES"), x + 38, y + 30, 0xFF402815, false);
        
        int currentY = y + 55;
        currentY = drawWrappedString(guiGraphics, Component.literal("Requirements for T" + (this.tier + 1) + ":"), x + 20, currentY, 96, 0xFF8F6D22) + 3;
        
        currentY = drawWrappedString(guiGraphics, Component.literal("✔ Mage Reputation"), x + 20, currentY, 96, 0xFF1E5E2F) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("✔ Reactor Boss Flag"), x + 20, currentY, 96, 0xFF1E5E2F) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("✔ Colony Building Audit"), x + 20, currentY, 96, 0xFF1E5E2F) + 2;
        drawWrappedString(guiGraphics, Component.literal("✔ No active raids"), x + 20, currentY, 96, 0xFF1E5E2F);

        // Right Page: Structural Upgrade Action
        guiGraphics.drawString(this.font, Component.literal("CONSTRUCTION"), x + 144, y + 30, 0xFF402815, false);
        
        drawWrappedString(guiGraphics, Component.literal("Upgrade the Town Hall to increase territory bounds and unlock high-tier structures."), x + 138, y + 55, 96, 0xFF4B382A);
    }

    private void renderPermissionsTab(GuiGraphics guiGraphics, int x, int y) {
        // Left Page: Permission Ranks
        guiGraphics.drawString(this.font, Component.literal("PERMISSIONS"), x + 38, y + 30, 0xFF402815, false);
        
        int currentY = y + 55;
        currentY = drawWrappedString(guiGraphics, Component.literal("Active Ranks:"), x + 20, currentY, 96, 0xFF8F6D22) + 3;
        currentY = drawWrappedString(guiGraphics, Component.literal("• Owner (Full Control)"), x + 20, currentY, 96, 0xFF4B382A) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("• Officer (Manage claims)"), x + 20, currentY, 96, 0xFF4B382A) + 2;
        drawWrappedString(guiGraphics, Component.literal("• Friend (Interact only)"), x + 20, currentY, 96, 0xFF4B382A);

        // Right Page: Operations Toggles
        guiGraphics.drawString(this.font, Component.literal("RANK SETTINGS"), x + 142, y + 30, 0xFF402815, false);
        
        currentY = y + 55;
        currentY = drawWrappedString(guiGraphics, Component.literal("Allow Guest Place:  [On]"), x + 138, currentY, 96, 0xFF355E3B) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("Allow Guest Break: [Off]"), x + 138, currentY, 96, 0xFF8B2500) + 2;
        currentY = drawWrappedString(guiGraphics, Component.literal("Allow Chest Open:  [Off]"), x + 138, currentY, 96, 0xFF8B2500) + 2;
        drawWrappedString(guiGraphics, Component.literal("PVP in Claims:     [Off]"), x + 138, currentY, 96, 0xFF8B2500);
    }
}
