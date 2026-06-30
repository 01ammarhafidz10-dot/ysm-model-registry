# NeoForge 1.21.1 Minecraft Mod Project

Welcome to your NeoForge Minecraft Mod project! This workspace is prepared with the NeoForge Mod Development Kit (MDK) using ModDevGradle.

## Project Structure
- [src/main/java](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/src/main/java) - Contains the Java source code of your mod.
- [src/main/resources](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/src/main/resources) - Contains resources such as `neoforge.mods.toml`, textures, models, blockstates, and lang files.
- [build.gradle](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/build.gradle) - Gradle build configuration.
- [gradle.properties](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/gradle.properties) - Project-wide settings and version configurations.

## Modding Commands
You can run the following gradle commands from the project root:

- **Run Dev Client**:
  ```bash
  ./gradlew runClient
  ```
  *Launches the game with your mod pre-loaded for testing.*

- **Build Mod JAR**:
  ```bash
  ./gradlew build
  ```
  *Compiles the mod and generates a `.jar` file in [build/libs/](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/build/libs).*

## Testing with TLauncher
To test your built mod on TLauncher:
1. Run `./gradlew build` to generate the mod jar.
2. Locate the compiled jar file in [build/libs/](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/build/libs).
3. Copy the jar file to your TLauncher Minecraft profile's `mods` folder (usually located at `~/.minecraft/mods/` on Linux).
4. Run NeoForge 1.21.1 from TLauncher.

## Workspace Customization
This workspace is configured with Gemini CLI settings:
- Plans directory: [.gemini/plans](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/.gemini/plans)
- Workspace policies: [.gemini/policies](file:///home/ammar/.gemini/antigravity/scratch/neoforge-mod-1.21.1/.gemini/policies)
