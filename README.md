# Crossover Font — Fabric client project

Target: Minecraft Java 1.21.11, Fabric, Java 21.

## Current status

This is an **initial source scaffold**, not a finished mod and not a compiled JAR.

Included:
- Fabric Loom Gradle project structure
- Fabric client entrypoint
- `/font` client command placeholder
- dependency and metadata configuration

Not included yet:
- the eight actual font files/glyph designs
- the font-selection GUI
- per-player saved font preferences
- weapon-name-only rendering/filtering
- server plugin implementation
- tested or compiled `.jar`

The command intentionally reports that the selector is not implemented. It does not pretend to change item names or fonts.

## Build

Use Java 21 and Gradle (or add the Gradle wrapper) then run:

```bash
gradle build
```

The output JAR, if the configured dependency versions resolve and compilation succeeds, will be in `build/libs/`.

## Next implementation milestone

Implement the client font selection screen and persistent local preference, then implement weapon-name-only text rendering for the six requested weapon categories. Verify exact 1.21.11 Yarn APIs before compiling.
