# URBAN CHAOS

Modern city-life and vehicle expansion for **Minecraft 1.19.4 / Fabric**.

## Requirements
- Java 17
- Minecraft 1.19.4
- Fabric Loader 0.14.21 or newer (compatible with Minecraft 1.19.4)
- Fabric API for Minecraft 1.19.4

## Build on GitHub Actions
1. Upload the entire contents of this project folder to your GitHub repository. Keep the hidden `.github` folder.
2. Push to `main` or `master`, or open **Actions → Build URBAN CHAOS → Run workflow**.
3. When the workflow finishes, open the run and download the artifact named `urban-chaos-fabric-1.19.4`.
4. The compiled mod `.jar` is inside the downloaded artifact.

The workflow uses Java 17 and Gradle 8.1.1, then runs `gradle build --no-daemon`.

## Build locally
Run `gradle build --no-daemon` from this directory. The mod JAR will be in `build/libs/`.

## Current prototype (0.1.0)
- Fabric mod entrypoints and registries
- A first drivable car entity prototype
- Car spawn egg
- Basic forward acceleration, coasting and player mounting
- English and Russian translations
- Client renderer placeholder (a temporary red block, not the final car model)

## Roadmap
1. Replace placeholder with a detailed car model and textures.
2. Add steering, reverse, braking, collision tuning, passenger animation and sounds.
3. Add vehicle variants, fuel, damage and repair.
4. Add roads, signs, traffic lights, street furniture and city buildings.
5. Add city NPCs, jobs, shops, money and property systems.

This is an early development scaffold, not a finished full-scale mod. The first vehicle visuals are intentionally temporary.


### Current prototype note
The car is placed with the **Car** item by using it on a block. It is intentionally a regular item rather than Minecraft SpawnEggItem: in 1.19.4, SpawnEggItem only supports MobEntity types, while this vehicle is a custom Entity.
