# Veyl-Hitbox

A lightweight, client-side Fabric mod that expands actual entity bounding boxes, visible debug outlines, and client-side targeting.

## Supported Minecraft versions

| Minecraft | Minimum Fabric Loader | Fabric API | Java |
|---|---:|---:|---:|
| 1.21.11 | 0.18.5 | 0.141.6+1.21.11 | 21 |
| 26.1 | 0.18.5 | 0.145.1+26.1 | 25 |
| 26.1.2 | 0.19.3 | 0.155.3+26.1.2 | 25 |
| 26.2 | 0.19.3 | 0.161.0+26.2 | 25 |
| 26.3 | 0.19.5 | 0.168.0+26.3 | 25 |

## Configuration

After the first launch, edit `.minecraft/config/veyl-hitbox.properties`:

- `enabled=true` turns the expansion on or off.
- `players_only=true` applies it only to player entities.
- `extra_margin=1.0` expands each side of the actual entity bounding box by 1.0 block by default. This enlarges the F3+B outline and client-side targeting area. Allowed range: 0.0–1.5. Because this changes the actual bounding box, it can also affect client-side collision and movement calculations. Existing untouched default configs are automatically upgraded from 0.15 to 1.0; custom values are preserved.

Restart Minecraft after changing the file.

## Important behavior

This modifies the **client-side targeting margin**, not entity physics, collision, reach, or server hitboxes. It can make entities easier to select with the crosshair, but a multiplayer server still validates attacks using its own hit detection and rules. It does not bypass server-side reach or anti-cheat checks.

Install the JAR matching your exact Minecraft version in the Fabric `mods` folder. Fabric API is required.
