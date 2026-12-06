# MobsScale

Adaptive entity performance for Minecraft. Dynamically scales entity tick rate based on FPS.

## How it works

MobsScale monitors your FPS in real-time and automatically reduces the tick rate of distant entities when performance drops:

| FPS | Level | Behavior |
|-----|-------|----------|
| 55+ | FULL | All entities tick normally |
| 35–54 | REDUCED | Distant entities tick every 2nd frame |
| 20–34 | MINIMAL | Distant entities tick every 3rd frame |
| < 20 | OFF | Distant entities frozen |

Entities within 16 blocks of the player are **never** affected.

## Requirements

- Minecraft 26.3
- Java 25
- [Fabric Loader](https://fabricmc.net/use/)
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Installation

1. Install Fabric Loader
2. Download the latest release jar
3. Drop it in your `.minecraft/mods` folder
4. Play

## Development

```bash
./gradlew build   