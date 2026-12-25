# Fern & Fable 1.0.0

A cozy homestead and exploration mod for **Minecraft Java 1.21.1 / NeoForge 21.1.x**.

## Build

- Install a 64-bit Java 21 JDK.
- Install Gradle 8.8+ (or generate a wrapper with `gradle wrapper`).
- From this directory run `gradle build`.
- The jar is written to `build/libs/fernandfable-1.0.0.jar`.
- Put the jar in the `mods` folder of a Minecraft 1.21.1 NeoForge installation.

Run a development client with `gradle runClient`.

## Included gameplay in this source release

- 12 plantable crops: turnip, cabbage, tomato, onion, lettuce, rice, corn, strawberry, blueberry, cranberry, garlic and herb.
- Harvest items, seed items, growth stages, farmland planting and crop drops.
- Food ingredients and prepared foods with hunger/saturation values.
- A dedicated creative tab, bilingual names (English/Russian), original pixel item and crop textures.
- Craftable homestead blocks: kitchen counter, pantry, flower box, planter, picnic blanket, camp lantern and field journal block.
- A season calendar utility: 28 Minecraft-day year, seven days per season, based on Overworld day time.
- Data-pack crafting recipes for several cozy foods and utility blocks.

## Scope and compatibility notes

This is a self-contained first-party mod project, not a modpack. It does not bundle third-party mods, shader packs or resource packs. The supplied source implements the crop, item, food, decor, recipe and calendar foundations. It does **not** claim to implement advanced animal husbandry/horse needs, custom biome world-generation, a separate dimension, photography UI, multiplayer card games, vehicle physics, or a full Cozy/Classic world-creation flow. Those systems require substantial additional entity, worldgen, networking and UI work and are not represented as present in this build.

## Controls / gameplay

Use a crop seed on hydrated or dry farmland with an empty block above it. Crops advance through seven growth stages using Minecraft's normal random-tick system. Harvest mature crops and replant with the seed item. Use the Fern & Fable creative tab to inspect all mod content.

Seasons are calculated as four seven-day periods from the Overworld's day counter. The calendar utility exposes the current season and day for future gameplay integrations; vanilla crop growth is not yet season-gated.

## Mod metadata

- Mod ID: `fernandfable`
- Version: `1.0.0`
- Minecraft: `1.21.1`
- NeoForge: `21.1.268`
- Java: `21`
