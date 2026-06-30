package com.example.examplemod.features.colony;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.init.EntityInit;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.EnumSet;
import java.util.UUID;

public class CitizenEntity extends PathfinderMob implements GeoEntity {

    public static final String[] SKINS = {
        "nikke_dorothy_doro",
        "nikke_shifty_doro",
        "nikke_syuen_xmas_doro",
        "nikke_syuen_doro",
        "nikke_marian",
        "dbd_frank_zipver",
        "dragonraja_xia_mi",
        "shovelforge_aiber",
        "fgo_mashu_kirieraito_zipver",
        "pf_perry",
        "senko_san_1",
        "senko_san_3",
        "senko_san_4",
        "senko_san_0",
        "touhou_kagiyama_hina_zipver",
        "touhou_flandre_1_zipver",
        "touhou_patchouli_knowledge_zipver",
        "touhou_hatate_1_0",
        "touhou_izayoi_sakuya_zipver",
        "snf_frieren",
        "hsr_stelle",
        "hsr_clara_1",
        "hsr_kafka_0",
        "hsr_clara_0",
        "hsr_seele_1",
        "hsr_dr_ratio",
        "hsr_clara_2",
        "hsr_pompom",
        "hsr_danheng_il",
        "meme_yuantoumaodie",
        "meme_bananacat",
        "idolmaster_higuchi",
        "nar_madara_zipver",
        "nar_obito_0",
        "um_gold_ship",
        "um_smart_falcon",
        "um_mcqueen",
        "apexlegends_valkyrie",
        "jennymod_ellie",
        "jennymod_bia",
        "jennymod_sayomodel_je1",
        "jennymod_jenny",
        "atelier_reisalin_stout",
        "ba_sensei",
        "ba_arona_0",
        "ba_kisaki_alt__v1_0",
        "ba_shiroko_terror__v1_0",
        "ba_kisaki_with_coat__v1_0",
        "ba_hoshino",
        "ba_saki"
    };
    private static final EntityDataAccessor<String> COLONY_ID = SynchedEntityData.defineId(CitizenEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> SKIN_TYPE = SynchedEntityData.defineId(CitizenEntity.class, EntityDataSerializers.STRING);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public CitizenEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(COLONY_ID, "");
        builder.define(SKIN_TYPE, "kazuha");
    }

    public UUID getColonyId() {
        String idStr = this.entityData.get(COLONY_ID);
        if (idStr.isEmpty()) return null;
        try {
            return UUID.fromString(idStr);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public void setColonyId(UUID colonyId) {
        this.entityData.set(COLONY_ID, colonyId == null ? "" : colonyId.toString());
    }

    public String getSkinType() {
        return this.entityData.get(SKIN_TYPE);
    }

    public void setSkinType(String skinType) {
        this.entityData.set(SKIN_TYPE, skinType == null || skinType.isEmpty() ? "kazuha" : skinType);
    }

    @Override
    public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString("ColonyId", this.entityData.get(COLONY_ID));
        compound.putString("SkinType", this.getSkinType());
    }

    @Override
    public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("ColonyId")) {
            this.entityData.set(COLONY_ID, compound.getString("ColonyId"));
        }
        if (compound.contains("SkinType")) {
            this.setSkinType(compound.getString("SkinType"));
        }
    }


    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ReturnToTownHallGoal(this));
        this.goalSelector.addGoal(2, new ColonyWanderGoal(this));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.level() instanceof ServerLevel serverLevel) {
            // Verify and replenish population if citizen count drops below 3
            if (this.tickCount % 100 == 0) {
                checkAndReplenish(serverLevel);
            }
        }
    }

    private void checkAndReplenish(ServerLevel level) {
        UUID cid = this.getColonyId();
        if (cid == null) return;

        ColonySavedData savedData = ColonySavedData.get(level);
        long count = savedData.getCitizensForColony(cid).size();
        if (count < 3) {
            ColonyCache.ColonyData colony = ColonyCache.get(cid);
            if (colony != null) {
                BlockPos pos = colony.pos();
                CitizenEntity citizen = new CitizenEntity(EntityInit.CITIZEN.get(), level);
                
                int dx = 2 + level.random.nextInt(9);
                int dz = 2 + level.random.nextInt(9);
                if (level.random.nextBoolean()) dx = -dx;
                if (level.random.nextBoolean()) dz = -dz;
                BlockPos target = pos.offset(dx, 0, dz);
                BlockPos spawnPos = level.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, target);
                
                citizen.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
                
                String[] names = {
                    "Alden", "Beatrice", "Cedric", "Dahlia", "Elric", "Faye", "Gideon", "Hilda", "Igor",
                    "Juliet", "Kaelen", "Lyra", "Milo", "Nora", "Orin", "Petra", "Quentin", "Rowena",
                    "Silas", "Tessa", "Urias", "Valerie", "Wyatt", "Yvaine", "Zander"
                };
                String name = names[level.random.nextInt(names.length)];
                citizen.setCustomName(Component.literal(name));
                citizen.setCustomNameVisible(true);
                citizen.setColonyId(cid);
                String skin = SKINS[level.random.nextInt(SKINS.length)];
                citizen.setSkinType(skin);

                int strength = 1 + level.random.nextInt(5);
                int intelligence = 1 + level.random.nextInt(5);
                int dexterity = 1 + level.random.nextInt(5);

                CitizenRecord record = new CitizenRecord(
                        citizen.getUUID(),
                        cid,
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
            }
        }
    }

    @Override
    public void die(net.minecraft.world.damagesource.DamageSource damageSource) {
        super.die(damageSource);
        if (!this.level().isClientSide() && this.getColonyId() != null) {
            ColonySavedData savedData = ColonySavedData.get((net.minecraft.server.level.ServerLevel) this.level());
            savedData.removeCitizen(this.getUUID());
        }
    }


    // --- GeckoLib 4 Animation System Integration ---
    
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, state -> {
            if (state.isMoving()) {
                return state.setAndContinue(RawAnimation.begin().thenLoop("walk"));
            }
            return state.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }));
    }


    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    // --- AI Goal Pathfinder Implementations ---

    private static class ColonyWanderGoal extends Goal {
        private final CitizenEntity citizen;
        private double destX;
        private double destY;
        private double destZ;

        public ColonyWanderGoal(CitizenEntity citizen) {
            this.citizen = citizen;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (this.citizen.level().isNight() || this.citizen.getColonyId() == null) {
                return false;
            }
            if (this.citizen.getRandom().nextInt(60) != 0 && !this.citizen.getNavigation().isDone()) {
                return false;
            }
            UUID cid = this.citizen.getColonyId();
            ColonyCache.ColonyData colony = ColonyCache.get(cid);
            if (colony != null) {
                BlockPos center = colony.pos();
                int rx = center.getX() - 64 + this.citizen.random.nextInt(128);
                int rz = center.getZ() - 64 + this.citizen.random.nextInt(128);
                BlockPos dest = this.citizen.level().getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, new BlockPos(rx, 0, rz));
                this.destX = dest.getX() + 0.5;
                this.destY = dest.getY();
                this.destZ = dest.getZ() + 0.5;
                return true;
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return !this.citizen.getNavigation().isDone() && !this.citizen.level().isNight();
        }

        @Override
        public void start() {
            this.citizen.getNavigation().moveTo(this.destX, this.destY, this.destZ, 1.0D);
        }
    }

    private static class ReturnToTownHallGoal extends Goal {
        private final CitizenEntity citizen;
        private double destX;
        private double destY;
        private double destZ;

        public ReturnToTownHallGoal(CitizenEntity citizen) {
            this.citizen = citizen;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return this.citizen.level().isNight() && this.citizen.getColonyId() != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.citizen.level().isNight() && !this.citizen.getNavigation().isDone();
        }

        @Override
        public void start() {
            UUID cid = this.citizen.getColonyId();
            ColonyCache.ColonyData colony = ColonyCache.get(cid);
            if (colony != null) {
                BlockPos center = colony.pos();
                int dx = 1 + this.citizen.random.nextInt(8);
                int dz = 1 + this.citizen.random.nextInt(8);
                if (this.citizen.random.nextBoolean()) dx = -dx;
                if (this.citizen.random.nextBoolean()) dz = -dz;
                
                BlockPos target = center.offset(dx, 0, dz);
                BlockPos dest = this.citizen.level().getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, target);
                this.destX = dest.getX() + 0.5;
                this.destY = dest.getY();
                this.destZ = dest.getZ() + 0.5;
                this.citizen.getNavigation().moveTo(this.destX, this.destY, this.destZ, 1.0D);
            }
        }

        @Override
        public void tick() {
            double dist = this.citizen.distanceToSqr(this.destX, this.destY, this.destZ);
            if (dist < 4.0D) {
                // HOOKUP: citizen_housing_logic
                // Required system: housing_bed_registry
            }
        }
    }
}
