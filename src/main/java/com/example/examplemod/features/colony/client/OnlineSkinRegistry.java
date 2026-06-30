package com.example.examplemod.features.colony.client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;

import java.io.*;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class OnlineSkinRegistry {
    private static final String REGISTRY_URL = "https://raw.githubusercontent.com/Elaina69/Yes-Steve-Model-Repo/main/skins_registry.json";
    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.ALWAYS).build();
    private static final Gson GSON = new Gson();
    
    private static boolean isFetching = false;
    private static final Map<String, CompletableFuture<Void>> activeDownloads = new HashMap<>();

    public static boolean isFetching() {
        return isFetching;
    }

    public static boolean isDownloading(String id) {
        return activeDownloads.containsKey(id) && !activeDownloads.get(id).isDone();
    }

    public static CompletableFuture<Void> fetchRegistry() {
        if (isFetching) {
            return CompletableFuture.completedFuture(null);
        }
        isFetching = true;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(REGISTRY_URL))
                .GET()
                .build();

        return HTTP_CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAcceptAsync(response -> {
                    if (response.statusCode() == 200) {
                        Type listType = new TypeToken<List<LocalRegistryCache.SkinEntry>>() {}.getType();
                        List<LocalRegistryCache.SkinEntry> onlineList = GSON.fromJson(response.body(), listType);
                        if (onlineList != null) {
                            mergeAndSave(onlineList);
                        }
                    }
                    isFetching = false;
                }, Minecraft.getInstance()::execute)
                .exceptionally(ex -> {
                    com.example.examplemod.ExampleMod.LOGGER.error("Failed to fetch online skin registry", ex);
                    isFetching = false;
                    return null;
                });
    }

    private static void mergeAndSave(List<LocalRegistryCache.SkinEntry> onlineList) {
        LocalRegistryCache.load();
        List<LocalRegistryCache.SkinEntry> localList = LocalRegistryCache.getEntries();
        Map<String, Boolean> downloadedMap = new HashMap<>();
        for (LocalRegistryCache.SkinEntry entry : localList) {
            downloadedMap.put(entry.id, entry.downloaded);
        }

        List<LocalRegistryCache.SkinEntry> merged = new ArrayList<>();
        for (LocalRegistryCache.SkinEntry onlineEntry : onlineList) {
            onlineEntry.downloaded = downloadedMap.getOrDefault(onlineEntry.id, false);
            merged.add(onlineEntry);
        }

        LocalRegistryCache.setEntries(merged);
    }

    public static CompletableFuture<Void> downloadSkin(String rawId, String zipUrl) {
        final String id = rawId.toLowerCase().replaceAll("[^a-z0-9_.-]", "").replaceAll("_+", "_");
        if (isDownloading(id)) {
            return activeDownloads.get(id);
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(zipUrl))
                .GET()
                .build();

        CompletableFuture<Void> future = HTTP_CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray())
                .thenAcceptAsync(response -> {
                    if (response.statusCode() == 200) {
                        try {
                            extractAndRegister(id, response.body());
                            LocalRegistryCache.setDownloaded(id, true);
                            
                            // Trigger Resource Reload
                            Minecraft.getInstance().execute(() -> {
                                Minecraft.getInstance().reloadResourcePacks();
                            });
                        } catch (IOException e) {
                            throw new CompletionException(e);
                        }
                    } else {
                        throw new RuntimeException("HTTP request failed with status: " + response.statusCode());
                    }
                })
                .exceptionally(ex -> {
                    com.example.examplemod.ExampleMod.LOGGER.error("Failed to download skin: " + id, ex);
                    return null;
                });

        activeDownloads.put(id, future);
        return future;
    }

    private static void extractAndRegister(String rawId, byte[] zipBytes) throws IOException {
        final String id = rawId.toLowerCase().replaceAll("[^a-z0-9_.-]", "").replaceAll("_+", "_");
        File skinsDir = LocalRegistryCache.getSkinsDirectory();
        File rawExtractDir = new File(skinsDir, "skins_raw" + File.separator + id);
        if (!rawExtractDir.exists()) {
            rawExtractDir.mkdirs();
        }

        // 1. Unzip with Zip Slip Directory Traversal Vulnerability Checks
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
            ZipEntry entry;
            String canonicalDestDir = rawExtractDir.getCanonicalPath();
            
            while ((entry = zis.getNextEntry()) != null) {
                File targetFile = new File(rawExtractDir, entry.getName());
                String canonicalDestFile = targetFile.getCanonicalPath();
                
                // Guard against Zip Slip directory traversal
                if (!canonicalDestFile.startsWith(canonicalDestDir + File.separator)) {
                    throw new SecurityException("Directory traversal attack detected: " + entry.getName());
                }

                if (entry.isDirectory()) {
                    targetFile.mkdirs();
                } else {
                    targetFile.getParentFile().mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(targetFile)) {
                        zis.transferTo(fos);
                    }
                }
                zis.closeEntry();
            }
        }

        // 2. Identify required model files from rawExtractDir
        File mainJson = findFileRecursively(rawExtractDir, "main.json");
        File animJson = findFileRecursively(rawExtractDir, "main.animation.json");
        File texPng = findFileRecursively(rawExtractDir, "texture.png");
        if (texPng == null) {
            texPng = findFileRecursively(rawExtractDir, "skin.png");
        }
        if (texPng == null) {
            texPng = findPngFileRecursively(rawExtractDir);
        }

        if (mainJson == null || animJson == null || texPng == null) {
            deleteDirectoryRecursively(rawExtractDir);
            throw new FileNotFoundException("Required model assets (main.json, main.animation.json, png texture) not found in zip");
        }

        // 3. Move files to official mod asset structure
        File targetGeoDir = new File(skinsDir, "geo" + File.separator + "entity");
        File targetAnimDir = new File(skinsDir, "animations" + File.separator + "entity");
        File targetTexDir = new File(skinsDir, "textures" + File.separator + "entity" + File.separator + "citizen");

        targetGeoDir.mkdirs();
        targetAnimDir.mkdirs();
        targetTexDir.mkdirs();

        Files.copy(mainJson.toPath(), new File(targetGeoDir, "citizen_" + id + ".geo.json").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        copyAndSanitizeAnimation(animJson, new File(targetAnimDir, "citizen_" + id + ".animation.json"));
        Files.copy(texPng.toPath(), new File(targetTexDir, "citizen_" + id + ".png").toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        // 4. Cleanup temporary folders
        deleteDirectoryRecursively(rawExtractDir);
    }

    private static void copyAndSanitizeAnimation(File source, File target) throws IOException {
        try (FileReader reader = new FileReader(source)) {
            com.google.gson.JsonObject data = GSON.fromJson(reader, com.google.gson.JsonObject.class);
            if (data != null) {
                if (data.has("animations") && data.get("animations").isJsonObject()) {
                    com.google.gson.JsonObject anims = data.getAsJsonObject("animations");
                    com.google.gson.JsonObject filtered = new com.google.gson.JsonObject();
                    for (String key : anims.keySet()) {
                        String lowerKey = key.toLowerCase();
                        if (lowerKey.equals("idle") || lowerKey.equals("walk") || lowerKey.equals("run")) {
                            filtered.add(key, anims.get(key));
                        }
                    }
                    if (filtered.keySet().size() > 0) {
                        data.add("animations", filtered);
                    }
                }
                
                sanitizeJsonElement(data);
                
                try (FileWriter writer = new FileWriter(target)) {
                    GSON.toJson(data, writer);
                }
            } else {
                Files.copy(source.toPath(), target.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception e) {
            com.example.examplemod.ExampleMod.LOGGER.error("Failed to sanitize animation: " + source.getName(), e);
            Files.copy(source.toPath(), target.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static void sanitizeJsonElement(com.google.gson.JsonElement element) {
        if (element.isJsonObject()) {
            com.google.gson.JsonObject obj = element.getAsJsonObject();
            for (String key : obj.keySet()) {
                com.google.gson.JsonElement child = obj.get(key);
                if (child.isJsonPrimitive() && child.getAsJsonPrimitive().isString()) {
                    String val = child.getAsString();
                    if (shouldSanitizeMolang(val)) {
                        obj.addProperty(key, "0.0");
                    }
                } else {
                    sanitizeJsonElement(child);
                }
            }
        } else if (element.isJsonArray()) {
            com.google.gson.JsonArray arr = element.getAsJsonArray();
            for (int i = 0; i < arr.size(); i++) {
                com.google.gson.JsonElement child = arr.get(i);
                if (child.isJsonPrimitive() && child.getAsJsonPrimitive().isString()) {
                    String val = child.getAsString();
                    if (shouldSanitizeMolang(val)) {
                        arr.set(i, new com.google.gson.JsonPrimitive("0.0"));
                    }
                } else {
                    sanitizeJsonElement(child);
                }
            }
        }
    }

    private static boolean shouldSanitizeMolang(String expr) {
        String lower = expr.toLowerCase();
        if (lower.contains("v.") || lower.contains("variable.")) {
            return true;
        }
        if (lower.contains("q.position") || lower.contains("query.position")) {
            return true;
        }
        if (lower.contains("q.") || lower.contains("query.")) {
            String noSpace = lower.replaceAll("\\s+", "");
            if (noSpace.contains("query.") && noSpace.matches(".*query\\.[a-z0-9_]+\\(.*")) {
                return true;
            }
            if (noSpace.contains("q.") && noSpace.matches(".*q\\.[a-z0-9_]+\\(.*")) {
                return true;
            }
        }
        return false;
    }

    private static File findFileRecursively(File dir, String filename) {
        File[] files = dir.listFiles();
        if (files == null) return null;
        for (File f : files) {
            if (f.isDirectory()) {
                File found = findFileRecursively(f, filename);
                if (found != null) return found;
            } else if (f.getName().equals(filename)) {
                return f;
            }
        }
        return null;
    }

    private static File findPngFileRecursively(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return null;
        for (File f : files) {
            if (f.isDirectory()) {
                File found = findPngFileRecursively(f);
                if (found != null) return found;
            } else if (f.getName().endsWith(".png")) {
                return f;
            }
        }
        return null;
    }

    private static void deleteDirectoryRecursively(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    deleteDirectoryRecursively(f);
                } else {
                    f.delete();
                }
            }
        }
        dir.delete();
    }

    // Helper dummy exception class for HttpClient completable futures
    private static class CompletionException extends RuntimeException {
        public CompletionException(Throwable cause) {
            super(cause);
        }
    }
}
