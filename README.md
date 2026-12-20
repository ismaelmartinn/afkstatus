<div align="center">

# 🌙 AfkStatus

**A lightweight AFK plugin for Paper servers.**

[![Build](https://github.com/ismaelmartinn/afkstatus/actions/workflows/build.yml/badge.svg)](https://github.com/ismaelmartinn/afkstatus/actions/workflows/build.yml)
![Paper](https://img.shields.io/badge/Paper-26.4.1+-blue)
![Java](https://img.shields.io/badge/Java-25-orange)
![Version](https://img.shields.io/badge/version-0.2.0-lightgrey)
![Status](https://img.shields.io/badge/status-beta-yellow)
![License](https://img.shields.io/badge/license-MIT-green)

</div>

## Overview

AfkStatus lets players mark themselves as away from keyboard, protects them while they are away and lets everyone see who is currently idle. It is designed to be simple, lightweight and easy to configure.

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Commands](#commands)
- [Permissions](#permissions)
- [Configuration](#configuration)
- [Known limitations](#known-limitations)
- [Building from source](#building-from-source)
- [Roadmap](#roadmap)
- [Support](#support)
- [License](#license)

## Features

- Toggle your AFK status with `/afk`
- Server-wide announcement when a player goes AFK or returns
- Damage protection while AFK
- AFK status is cleared automatically when the player moves or disconnects
- List all AFK players with `/afk list`
- Action bar message when you go AFK
- Permission support, with `/afk reload` restricted to operators by default
- Fully configurable messages, reloadable without restarting the server

## Requirements

| Requirement | Version |
|---|---|
| Server software | [Paper](https://papermc.io) |
| Minecraft | 26.4.1 or newer |
| Java | 25 |

## Installation

1. Download the latest `.jar` from the [Releases](https://github.com/ismaelmartinn/afkstatus/releases) page.
2. Place it in your server's `plugins/` folder.
3. Restart the server.
4. Edit `plugins/AfkStatus/config.yml` as needed and run `/afk reload` to apply the changes.

## Commands

| Command | Description |
|---|---|
| `/afk` | Toggle your AFK status |
| `/afk list` | Show all AFK players |
| `/afk reload` | Reload the configuration |

## Permissions

| Permission | Description | Default |
|---|---|---|
| `afkstatus.use` | Use `/afk` and `/afk list` | Everyone |
| `afkstatus.reload` | Use `/afk reload` | Operators |

## Configuration

Default `config.yml`:

```yaml
mensajes:
  afk: " está AFK."
  ya-no-afk: " ha vuelto."
  lista-vacia: "No hay nadie AFK ahora mismo."
  recargado: "Configuración recargada."
  solo-jugadores: "El comando solo lo puede ejecutar un jugador."
  lista-uno: "Hay {cantidad} jugador AFK:"
  lista-varios: "Hay {cantidad} jugadores AFK:"
  ya-no-afk-actionbar: "Has vuelto"
  afk-actionbar: "Estás AFK · Muévete para volver"
```

| Placeholder | Description |
|---|---|
| `{cantidad}` | Number of AFK players |

Default messages are in Spanish. They can be translated freely in `config.yml` and applied with `/afk reload`.

## Known limitations

This is a beta release. The following limitations apply to version `0.2.0`:

- **No automatic AFK detection:** players must use `/afk` manually.
- **Spanish default messages:** an English configuration is planned.

## Building from source

Requires JDK 25.

```bash
git clone https://github.com/ismaelmartinn/afkstatus.git
cd afkstatus
./gradlew build
```

The compiled plugin is generated in `build/libs/`.

Every push is built automatically with GitHub Actions. Development builds can be downloaded from the [Actions](https://github.com/ismaelmartinn/afkstatus/actions) tab.

## Roadmap

- [x] Permissions for `/afk` and `/afk reload`
- [ ] Automatic AFK after a configurable period of inactivity
- [ ] `[AFK]` tag in the tab list
- [x] Action bar message when going AFK
- [ ] Persistent action bar reminder while AFK
- [ ] Colored messages with MiniMessage
- [ ] English default messages

## Support

Bug reports and feature requests are welcome in the [issue tracker](https://github.com/ismaelmartinn/afkstatus/issues).

When reporting a bug, please include your server version, plugin version and any relevant console errors.

## License

AfkStatus is released under the [MIT License](LICENSE).