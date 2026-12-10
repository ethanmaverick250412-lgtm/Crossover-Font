# Crossover Font — Fabric client source

Client-side Fabric mod source for Minecraft Java 1.21.11.

## Current implementation

- `/font` opens a two-column style selector.
- Eight styles are included: Vanilla, Ranked, Royal, Inferno, Frostbite, Runic, Cyber, and Gothic.
- The selected style is saved in `config/crossover-font.properties`.
- A client-side mixin transforms the displayed names of the selected tool/weapon classes only: swords, axes, maces, spears, pickaxes, tridents, bows, and crossbows.
- No item stats, recipes, models, or textures are changed.

## Important limitations

- This is a source project, **not a compiled JAR**.
- It has not yet been compiled or tested in Minecraft.
- The decorative styles use Unicode character substitutions. Exact glyph appearance depends on Minecraft's font fallback and the resource packs enabled by the player.
- Runic is a visual transliteration approximation, not a historically accurate translation system.
- This first client version does not synchronize preferences to other players. A separate server-side implementation and protocol are still needed for multiplayer per-viewer behavior.

## Build

Use Java 21 and Gradle:

```sh
gradle build
```

The output JAR, if the build succeeds, will be in `build/libs/`.

## Install

After a successful build, place the resulting JAR in the Fabric client's `mods` folder along with Fabric API for Minecraft 1.21.11.
