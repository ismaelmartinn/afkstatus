<div align="center">

# 🌙 AfkStatus

**A lightweight AFK plugin for Paper servers.**

Let players mark themselves as AFK, keep them safe while they're away, and see who is idle at a glance.

[![Build](https://github.com/ismaelmartinn/AfkStatus/actions/workflows/build.yml/badge.svg)](https://github.com/ismaelmartinn/AfkStatus/actions/workflows/build.yml)
![Paper](https://img.shields.io/badge/platform-Paper-blue)
![Java](https://img.shields.io/badge/Java-25-orange)
![Version](https://img.shields.io/badge/version-0.1.0-orange)
![Status](https://img.shields.io/badge/status-beta-yellow)
![License](https://img.shields.io/badge/license-MIT-green)

</div>

---

## ✨ Features

- **`/afk` command** to toggle your AFK status
- **Server-wide announcements** when a player goes AFK or comes back
- **Damage protection** — AFK players don't take damage
- **Automatic return** — moving removes your AFK status
- **Clean disconnects** — leaving the server clears your AFK status
- **`/afk list`** to see who is currently AFK
- **Configurable messages** in `config.yml`, reloadable with `/afk reload`

## 📋 Requirements

| Requirement | Version |
|---|---|
| Server software | [Paper](https://papermc.io) |
| Minecraft | 26.x (see the latest release for exact versions) |
| Java | 25 (required by Paper 26.1 and newer) |

## 📦 Installation

1. Download the latest `.jar` from the [Releases](../../releases) page.
2. Drop it into your server's `plugins/` folder.
3. Restart the server.
4. Edit `plugins/afk-plugin/config.yml` to your liking and run `/afk reload`.

## 💬 Commands

| Command | Description |
|---|---|
| `/afk` | Toggle your AFK status |
| `/afk list` | Show all AFK players |
| `/afk reload` | Reload the configuration |

> [!WARNING]
> Permissions are not implemented yet in `0.1.0`. All commands can currently be used by every player, including `/afk reload`. Permission support is planned for the next release.

## ⚙️ Configuration

Default `config.yml`:

```yaml
mensajes:
  afk: " está AFK."
  ya-no-afk: " ya no está AFK."
  lista-vacia: "No hay jugadores AFK."
  recargado: "Configuración recargada."
  solo-jugadores: "El comando solo lo puede ejecutar un jugador."
  lista-uno: "Hay {cantidad} jugador AFK:"
  lista-varios: "Hay {cantidad} jugadores AFK:"
```

| Placeholder | Replaced with |
|---|---|
| `{cantidad}` | Number of AFK players |

> [!NOTE]
> Default messages are in Spanish. You can translate them freely in `config.yml` and apply the changes with `/afk reload`.

## 🛠️ Building from source

```bash
git clone https://github.com/ismaelmartinn/AfkStatus.git
cd AfkStatus
./gradlew build
```

The compiled plugin will be in `build/libs/`. You need JDK 25 installed.

Every push is also built automatically by GitHub Actions. You can download the latest development build from the [Actions](../../actions) tab.

## 🗺️ Roadmap

- [ ] Permissions (`/afk` and `/afk reload`)
- [ ] Automatic AFK after a configurable period of inactivity
- [ ] `[AFK]` tag in the tab list
- [ ] Action bar reminder while AFK
- [ ] Colored messages with MiniMessage
- [ ] English default messages

## 🐛 Support

Found a bug or have an idea? Please [open an issue](../../issues).

When reporting a bug, include your server version, plugin version and any errors from the console.

## 📄 License

This project is licensed under the [MIT License](LICENSE).