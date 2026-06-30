package com.example.examplemod.features.colony;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ColonySavedData extends SavedData {
    private final Map<UUID, CitizenRecord> citizens = new HashMap<>();

    public ColonySavedData() {}

    public static ColonySavedData load(CompoundTag nbt, HolderLookup.Provider provider) {
        ColonySavedData data = new ColonySavedData();
        if (nbt.contains("Citizens", Tag.TAG_LIST)) {
            ListTag list = nbt.getList("Citizens", Tag.TAG_COMPOUND);
            for (int i = 0; i < list.size(); i++) {
                CompoundTag tag = list.getCompound(i);
                CitizenRecord.CODEC.parse(NbtOps.INSTANCE, tag)
                        .resultOrPartial(err -> System.err.println("Failed to parse citizen: " + err))
                        .ifPresent(record -> data.citizens.put(record.uuid(), record));
            }
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag compoundTag, HolderLookup.Provider provider) {
        ListTag list = new ListTag();
        for (CitizenRecord record : this.citizens.values()) {
            CitizenRecord.CODEC.encodeStart(NbtOps.INSTANCE, record)
                    .resultOrPartial(err -> System.err.println("Failed to save citizen: " + err))
                    .ifPresent(tag -> list.add((CompoundTag) tag));
        }
        compoundTag.put("Citizens", list);
        return compoundTag;
    }

    public static Factory<ColonySavedData> factory() {
        return new Factory<>(
                ColonySavedData::new,
                ColonySavedData::load,
                null
        );
    }

    public static ColonySavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(factory(), "colony_saved_data");
    }

    public Collection<CitizenRecord> getCitizensForColony(UUID colonyId) {
        java.util.List<CitizenRecord> filtered = new java.util.ArrayList<>();
        for (CitizenRecord record : this.citizens.values()) {
            if (colonyId.equals(record.colonyId())) {
                filtered.add(record);
            }
        }
        return filtered;
    }

    public Collection<CitizenRecord> getCitizens() {

        // HOOKUP: citizen_roster_data
        return this.citizens.values();
    }

    public CitizenRecord getCitizen(UUID uuid) {
        return this.citizens.get(uuid);
    }

    public void registerCitizen(CitizenRecord record) {
        this.citizens.put(record.uuid(), record);
        this.setDirty();
    }

    public void removeCitizen(UUID uuid) {
        this.citizens.remove(uuid);
        this.setDirty();
    }
}
