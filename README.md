# MobsScale

Adaptive entity performance for Minecraft. MobsScale watches your FPS and, when it drops, reduces how often far-away entities are updated, so the game stays smooth in busy areas.

## Features

- **FPS-based scaling:** the lower your FPS, the more updates are skipped for distant entities.
- **Full detail up close:** entities near you always keep full detail (distance is configurable).
- **Always exempt:** players, the Ender Dragon, and a lone Wither are never skipped (the dragon and Wither rules can be toggled).
- **In-game settings** through Mod Menu, saved to `config/mobsscale.json`.
- **F3 debug line** showing the running MobsScale version (enable it with `F3 + F6`).

## Requirements

- Minecraft 26.3
- [Fabric Loader](https://fabricmc.net/) 0.20.1 or newer
- [Fabric API](https://modrinth.com/mod/fabric-api)
- Java 25
- [Mod Menu](https://modrinth.com/mod/modmenu) (optional, adds the settings button)

## Installation

1. Install Fabric Loader and Fabric API for Minecraft 26.3.
2. Download the latest `MobsScale-<version>.jar` from the Releases page.
3. Put it in your `mods` folder and launch the game.

MobsScale runs on the client. It does not need to be installed on the server.

## Configuration

Open **Mod Menu → MobsScale → settings**, or edit `config/mobsscale.json`:

| Option | Default | Description |
|---|---|---|
| `enabled` | `true` | Turns MobsScale on or off |
| `fullDetailDistance` | `16` | Entities within this many blocks of a player always update fully |
| `exemptEnderDragon` | `true` | Never skip the Ender Dragon |
| `exemptSingleWither` | `true` | Never skip a Wither when there is only one nearby |

## Building from source

```
./gradlew build
```

The jar is created in `build/libs/`.

## Supported versions

| Minecraft | Branch |
|---|---|
| 26.3 | `26.3` |
| 26.4 | `26.4` (in progress) |

## Issues

Found a bug or have a suggestion? Open an issue: https://github.com/Bluerob369/MobsScale/issues

## License

MIT
