package com.example.examplemod.features.colony.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class LocalRegistryCache {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static List<SkinEntry> cache = new ArrayList<>();

    public static class SkinEntry {
        public String id;
        public String name;
        public String category;
        public String zip_url;
        public String preview_url;
        public boolean downloaded;
    }

    public static File getSkinsDirectory() {
        File dir = new File(Minecraft.getInstance().gameDirectory, "colony_skins");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static File getCacheFile() {
        return new File(getSkinsDirectory(), "registry_cache.json");
    }

    public static List<SkinEntry> getEntries() {
        if (cache.isEmpty()) {
            load();
        }
        return cache;
    }

    public static void load() {
        File file = getCacheFile();
        if (!file.exists()) {
            cache = new ArrayList<>();
            return;
        }

        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<SkinEntry>>() {}.getType();
            List<SkinEntry> loaded = GSON.fromJson(reader, listType);
            if (loaded != null) {
                cache = loaded;
            } else {
                cache = new ArrayList<>();
            }
        } catch (IOException e) {
            com.example.examplemod.ExampleMod.LOGGER.error("Failed to load local registry cache", e);
            cache = new ArrayList<>();
        }
    }

    public static void save() {
        File file = getCacheFile();
        try (FileWriter writer = new FileWriter(file)) {
            GSON.toJson(cache, writer);
        } catch (IOException e) {
            com.example.examplemod.ExampleMod.LOGGER.error("Failed to save local registry cache", e);
        }
    }

    public static void setEntries(List<SkinEntry> newEntries) {
        cache = newEntries;
        save();
    }

    public static void setDownloaded(String id, boolean downloaded) {
        for (SkinEntry entry : cache) {
            if (entry.id.equals(id)) {
                entry.downloaded = downloaded;
                save();
                break;
            }
        }
    }
}
