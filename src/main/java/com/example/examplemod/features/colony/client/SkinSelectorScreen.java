package com.example.examplemod.features.colony.client;

import com.example.examplemod.features.colony.CitizenEntity;
import com.example.examplemod.networking.ChangeCitizenSkinPacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class SkinSelectorScreen extends Screen {
    private final CitizenEntity citizen;
    private final String originalSkin;
    private LocalRegistryCache.SkinEntry selectedEntry;
    
    private List<LocalRegistryCache.SkinEntry> filteredSkins = new ArrayList<>();
    private int currentPage = 0;
    private static final int SKINS_PER_PAGE = 8;

    private EditBox searchBox;
    private Button nextButton;
    private Button prevButton;
    private Button actionButton;
    private final List<Button> skinGridButtons = new ArrayList<>();

    public SkinSelectorScreen(CitizenEntity citizen) {
        super(Component.literal("Skin Selector - " + citizen.getName().getString()));
        this.citizen = citizen;
        this.originalSkin = citizen.getSkinType();
        
        // Ensure local cache is loaded
        LocalRegistryCache.load();
        
        // Find selected entry corresponding to current skin
        for (LocalRegistryCache.SkinEntry entry : LocalRegistryCache.getEntries()) {
            if (entry.id.equals(originalSkin)) {
                this.selectedEntry = entry;
                break;
            }
        }
        
        // Fallback if not found in cache
        if (this.selectedEntry == null && !LocalRegistryCache.getEntries().isEmpty()) {
            this.selectedEntry = LocalRegistryCache.getEntries().get(0);
        }
        
        this.filteredSkins.addAll(LocalRegistryCache.getEntries());
    }

    @Override
    protected void init() {
        this.clearWidgets();
        this.skinGridButtons.clear();

        int guiWidth = 280;
        int guiHeight = 180;
        int leftPos = (this.width - guiWidth) / 2;
        int topPos = (this.height - guiHeight) / 2;

        // Search Box (Left Page)
        this.searchBox = new EditBox(this.font, leftPos + 10, topPos + 15, 110, 20, Component.literal("Search..."));
        this.searchBox.setResponder(this::onSearchChanged);
        this.addRenderableWidget(searchBox);

        // Skin selection grid
        int gridStartX = leftPos + 10;
        int gridStartY = topPos + 40;
        for (int i = 0; i < SKINS_PER_PAGE; i++) {
            final int index = i;
            Button skinBtn = Button.builder(Component.empty(), btn -> selectSkinFromGrid(index))
                    .bounds(gridStartX + (index % 2) * 60, gridStartY + (index / 2) * 22, 55, 20)
                    .build();
            this.skinGridButtons.add(skinBtn);
            this.addRenderableWidget(skinBtn);
        }

        // Pagination Buttons
        this.prevButton = this.addRenderableWidget(Button.builder(Component.literal("<"), btn -> changePage(-1))
                .bounds(leftPos + 10, topPos + 135, 30, 20).build());
        this.nextButton = this.addRenderableWidget(Button.builder(Component.literal(">"), btn -> changePage(1))
                .bounds(leftPos + 90, topPos + 135, 30, 20).build());

        // Context-aware Action Button (Confirm or Download)
        this.actionButton = this.addRenderableWidget(Button.builder(Component.literal("Confirm"), btn -> handleActionButton())
                .bounds(leftPos + 140, topPos + 145, 60, 20).build());

        // Cancel Button
        this.addRenderableWidget(Button.builder(Component.literal("Cancel"), btn -> onClose())
                .bounds(leftPos + 210, topPos + 145, 60, 20).build());

        // Refresh Online Registry in the background if empty
        if (LocalRegistryCache.getEntries().isEmpty()) {
            OnlineSkinRegistry.fetchRegistry().thenRun(this::refreshRegistryList);
        }

        updatePagination();
    }

    private void refreshRegistryList() {
        this.filteredSkins.clear();
        this.filteredSkins.addAll(LocalRegistryCache.getEntries());
        this.currentPage = 0;
        updatePagination();
    }

    private void onSearchChanged(String text) {
        this.filteredSkins = LocalRegistryCache.getEntries().stream()
                .filter(skin -> skin.name.toLowerCase().contains(text.toLowerCase()) || skin.category.toLowerCase().contains(text.toLowerCase()))
                .toList();
        this.currentPage = 0;
        updatePagination();
    }

    private void changePage(int direction) {
        this.currentPage += direction;
        updatePagination();
    }

    private void updatePagination() {
        int totalPages = Math.max(1, (int) Math.ceil(filteredSkins.size() / (double) SKINS_PER_PAGE));
        if (this.currentPage >= totalPages) this.currentPage = totalPages - 1;
        if (this.currentPage < 0) this.currentPage = 0;

        this.prevButton.active = this.currentPage > 0;
        this.nextButton.active = this.currentPage < totalPages - 1;

        int startIndex = this.currentPage * SKINS_PER_PAGE;
        for (int i = 0; i < SKINS_PER_PAGE; i++) {
            Button btn = this.skinGridButtons.get(i);
            int itemIndex = startIndex + i;
            if (itemIndex < filteredSkins.size()) {
                LocalRegistryCache.SkinEntry entry = filteredSkins.get(itemIndex);
                btn.visible = true;
                
                String btnText = entry.name;
                if (!entry.downloaded) {
                    btnText = "☁ " + btnText;
                }
                btn.setMessage(Component.literal(truncateSkinName(btnText)));
                btn.active = selectedEntry == null || !entry.id.equals(selectedEntry.id);
            } else {
                btn.visible = false;
            }
        }

        // Update Action Button State and Labels
        if (selectedEntry != null) {
            if (selectedEntry.downloaded) {
                this.actionButton.setMessage(Component.literal("Confirm"));
                this.actionButton.active = !selectedEntry.id.equals(originalSkin);
            } else {
                if (OnlineSkinRegistry.isDownloading(selectedEntry.id)) {
                    this.actionButton.setMessage(Component.literal("Downloading"));
                    this.actionButton.active = false;
                } else {
                    this.actionButton.setMessage(Component.literal("Download"));
                    this.actionButton.active = true;
                }
            }
        }
    }

    private String truncateSkinName(String name) {
        if (name.length() > 8) {
            return name.substring(0, 6) + "..";
        }
        return name;
    }

    private void selectSkinFromGrid(int localIndex) {
        int actualIndex = (this.currentPage * SKINS_PER_PAGE) + localIndex;
        if (actualIndex < filteredSkins.size()) {
            this.selectedEntry = filteredSkins.get(actualIndex);
            if (this.selectedEntry.downloaded) {
                // Instantly show live 3D preview on the client
                this.citizen.setSkinType(this.selectedEntry.id);
            }
            updatePagination();
        }
    }

    private void handleActionButton() {
        if (selectedEntry == null) return;

        if (selectedEntry.downloaded) {
            // Confirm Selection
            if (this.minecraft != null && this.minecraft.player != null) {
                this.minecraft.player.connection.send(new ChangeCitizenSkinPacket(citizen.getUUID(), selectedEntry.id));
            }
            this.onClose();
        } else {
            // Download Selection
            ReloadScreenPreserver.prepareForReload(citizen);
            OnlineSkinRegistry.downloadSkin(selectedEntry.id, selectedEntry.zip_url);
            updatePagination();
        }
    }

    @Override
    public void onClose() {
        // Revert client rendering if skin wasn't confirmed
        if (this.citizen.getSkinType() != null && !this.citizen.getSkinType().equals(originalSkin)) {
            this.citizen.setSkinType(originalSkin);
        }
        super.onClose();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        int leftPos = (this.width - 280) / 2;
        int topPos = (this.height - 180) / 2;

        // Draw Panel Backgrounds
        guiGraphics.fill(leftPos, topPos, leftPos + 280, topPos + 180, 0xAA000000);
        guiGraphics.fill(leftPos + 135, topPos + 10, leftPos + 270, topPos + 135, 0x33FFFFFF);

        // Draw Selected Skin metadata
        if (selectedEntry != null) {
            guiGraphics.drawString(this.font, "Skin: " + selectedEntry.name, leftPos + 140, topPos + 15, 0xFFFFFFFF, true);
            guiGraphics.drawString(this.font, "Category: " + selectedEntry.category, leftPos + 140, topPos + 27, 0xAAAAAAAA, true);
            
            if (selectedEntry.downloaded) {
                guiGraphics.drawString(this.font, "Status: Available", leftPos + 140, topPos + 39, 0xFF55FF55, true);
                
                // Render Live 3D Entity Preview
                int previewX = leftPos + 200;
                int previewY = topPos + 120;
                InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, previewX, previewY, 35, 0, 0, (float) (previewX - mouseX), (float) (previewY - 50 - mouseY), 0.0F, this.citizen);
            } else {
                guiGraphics.drawString(this.font, "Status: In Cloud", leftPos + 140, topPos + 39, 0xFFFF5555, true);
                guiGraphics.drawCenteredString(this.font, "[Cloud Preview]", leftPos + 200, topPos + 75, 0x88FFFFFF);
            }
        }

        // Draw Page Numbers
        int totalPages = Math.max(1, (int) Math.ceil(filteredSkins.size() / (double) SKINS_PER_PAGE));
        guiGraphics.drawCenteredString(this.font, (currentPage + 1) + " / " + totalPages, leftPos + 65, topPos + 140, 0xFFFFFFFF);
    }
}
