package com.example.examplemod.features.colony;

import com.example.examplemod.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class TownHallBlockEntity extends BlockEntity implements MenuProvider {

    private UUID colonyId;
    private String colonyName;
    private UUID ownerId;
    private int tier;

    public TownHallBlockEntity(BlockPos pos, BlockState state) {
        super(BlockInit.TOWN_HALL_ENTITY.get(), pos, state);
        this.colonyId = null;
        this.colonyName = "";
        this.tier = 1;
    }

    private boolean firstTick = true;
    private boolean demolishing = false;

    public boolean isDemolishing() {
        return demolishing;
    }

    public UUID getColonyId() { return colonyId; }
    public String getColonyName() { return colonyName; }
    public UUID getOwnerId() { return ownerId; }
    public int getTier() { return tier; }

    public void setColonyName(String name) {
        this.colonyName = name;
        setChanged();
    }

    public void setOwnerId(UUID ownerId) {
        this.ownerId = ownerId;
        setChanged();
    }

    public void setTier(int tier) {
        this.tier = tier;
        setChanged();
    }

    public void openMenu(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(this, this.getBlockPos());
            ColonyCache.sendSyncPacket(serverPlayer, this);

            // Retrieve the active roster from ColonySavedData and send RosterSyncPacket
            if (this.colonyId != null) {
                ColonySavedData savedData = ColonySavedData.get(serverPlayer.serverLevel());
                java.util.List<CitizenRecord> activeRoster = new java.util.ArrayList<>(savedData.getCitizensForColony(this.colonyId));
                net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(
                        serverPlayer,
                        new com.example.examplemod.networking.RosterSyncPacket(activeRoster)
                );
            }
        }
    }

    private int populationTick = 0;

    public void tick(net.minecraft.server.level.ServerLevel level) {
        if (this.firstTick) {
            this.firstTick = false;
            if (this.colonyId != null) {
                ColonyCache.update(this.colonyId, this.getBlockPos(), this.tier);
            }
        }
        if (this.colonyId != null) {
            this.populationTick++;
            if (this.populationTick % 100 == 0) { // check every 5 seconds
                replenishPopulation(level);
            }
        }
    }

    private void replenishPopulation(net.minecraft.server.level.ServerLevel level) {
        ColonySavedData savedData = ColonySavedData.get(level);
        long count = savedData.getCitizensForColony(this.colonyId).size();
        if (count < 3) {
            for (int i = 0; i < 3 - count; i++) {
                spawnCitizen(level, savedData);
            }
        }
    }

    private void spawnCitizen(net.minecraft.server.level.ServerLevel level, ColonySavedData savedData) {
        BlockPos townHallPos = this.getBlockPos();
        int dx = 2 + level.random.nextInt(9);
        int dz = 2 + level.random.nextInt(9);
        if (level.random.nextBoolean()) dx = -dx;
        if (level.random.nextBoolean()) dz = -dz;
        BlockPos target = townHallPos.offset(dx, 0, dz);
        BlockPos spawnPos = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, target);

        CitizenEntity citizen = new CitizenEntity(com.example.examplemod.init.EntityInit.CITIZEN.get(), level);
        citizen.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);

        String[] names = {
            "Alden", "Beatrice", "Cedric", "Dahlia", "Elric", "Faye", "Gideon", "Hilda", "Igor",
            "Juliet", "Kaelen", "Lyra", "Milo", "Nora", "Orin", "Petra", "Quentin", "Rowena",
            "Silas", "Tessa", "Urias", "Valerie", "Wyatt", "Yvaine", "Zander"
        };
        String name = names[level.random.nextInt(names.length)];
        citizen.setCustomName(Component.literal(name));
        citizen.setCustomNameVisible(true);
        citizen.setColonyId(this.colonyId);
        String skin = CitizenEntity.SKINS[level.random.nextInt(CitizenEntity.SKINS.length)];
        citizen.setSkinType(skin);

        int strength = 1 + level.random.nextInt(5);
        int intelligence = 1 + level.random.nextInt(5);
        int dexterity = 1 + level.random.nextInt(5);

        CitizenRecord record = new CitizenRecord(
                citizen.getUUID(),
                this.colonyId,
                name,
                "jobless",
                BlockPos.ZERO,
                strength,
                intelligence,
                dexterity,
                skin
        );

        savedData.registerCitizen(record);
        level.addFreshEntity(citizen);
        setChanged();
        com.example.examplemod.ExampleMod.LOGGER.info("Spawned new citizen: {} (ID: {})", name, citizen.getUUID());
    }


    @Override
    public Component getDisplayName() {
        return Component.translatable("gui.examplemod.town_hall");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new TownHallMenu(containerId, playerInventory, this.getBlockPos());
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (this.colonyId != null) {
            tag.putUUID("ColonyId", this.colonyId);
        }
        tag.putString("ColonyName", this.colonyName);
        if (this.ownerId != null) {
            tag.putUUID("OwnerId", this.ownerId);
        }
        tag.putInt("Tier", this.tier);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.hasUUID("ColonyId")) {
            this.colonyId = tag.getUUID("ColonyId");
        } else {
            this.colonyId = null;
        }
        this.colonyName = tag.getString("ColonyName");
        if (tag.hasUUID("OwnerId")) {
            this.ownerId = tag.getUUID("OwnerId");
        }
        this.tier = tag.getInt("Tier");
    }

    public void upgradeTownHall() {
        if (hasMageReputation() && isReactorBossCleared() && passesInfrastructureAudit()) {
            if (this.tier < 5) {
                this.tier++;
                setChanged();
                ExampleModDataCache.updateColony(this);
            }
        }
    }

    // =========================================================================
    // HOOKUP METHODS - Isolated for safe agent modification
    // =========================================================================

    private boolean hasMageReputation() {
        // HOOKUP: mage_guild_rep
        return true;
    }

    private boolean isReactorBossCleared() {
        // HOOKUP: boss_reactor_cleared
        // Required system: boss_progression_flags
        return true;
    }

    private boolean passesInfrastructureAudit() {
        // HOOKUP: infrastructure_building_audit
        return true;
    }

    public void startColony(Player player) {
        if (this.colonyId == null) {
            this.colonyId = UUID.randomUUID();
            this.colonyName = player.getName().getString() + "'s Colony";
            setChanged();
            ColonyCache.update(this.colonyId, this.getBlockPos(), this.tier);
            if (this.level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                replenishPopulation(serverLevel);
                if (player instanceof ServerPlayer serverPlayer) {
                    ColonyCache.sendSyncPacket(serverPlayer, this);
                    ColonySavedData savedData = ColonySavedData.get(serverLevel);
                    java.util.List<CitizenRecord> activeRoster = new java.util.ArrayList<>(savedData.getCitizensForColony(this.colonyId));
                    net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(
                            serverPlayer,
                            new com.example.examplemod.networking.RosterSyncPacket(activeRoster)
                    );
                }
            }
        }
    }

    public void removeColony(Player player) {
        if (this.colonyId != null) {
            if (this.level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                ColonyCache.remove(this.colonyId);
                
                ColonySavedData savedData = ColonySavedData.get(serverLevel);
                for (CitizenRecord record : new java.util.ArrayList<>(savedData.getCitizensForColony(this.colonyId))) {
                    net.minecraft.world.entity.Entity entity = serverLevel.getEntity(record.uuid());
                    if (entity != null) {
                        entity.discard();
                    }
                    savedData.removeCitizen(record.uuid());
                }
                
                this.colonyId = null;
                this.colonyName = "";
                this.demolishing = true;
                setChanged();
                serverLevel.destroyBlock(this.getBlockPos(), true);
            }
        }
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (this.level != null && !this.level.isClientSide() && this.colonyId != null) {
            if (!(this.level.getBlockState(this.getBlockPos()).getBlock() instanceof TownHallBlock)) {
                ColonyCache.remove(this.colonyId);
                if (this.level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
                    ColonySavedData savedData = ColonySavedData.get(serverLevel);
                    for (CitizenRecord record : new java.util.ArrayList<>(savedData.getCitizensForColony(this.colonyId))) {
                        net.minecraft.world.entity.Entity entity = serverLevel.getEntity(record.uuid());
                        if (entity != null) {
                            entity.discard();
                        }
                        savedData.removeCitizen(record.uuid());
                    }
                }
            }
        }
    }
}

class ExampleModDataCache {
    public static void updateColony(TownHallBlockEntity entity) {
        ColonyCache.update(entity.getColonyId(), entity.getBlockPos(), entity.getTier());
    }
}
