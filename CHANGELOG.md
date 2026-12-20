# Changelog

All notable changes to AfkStatus will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Planned
- Automatic AFK after a configurable period of inactivity
- `[AFK]` tag in the tab list
- Persistent action bar reminder while AFK
- Colored messages with MiniMessage
- English default messages

## [0.2.0] - 2026-12-21

### Added
- Permission `afkstatus.use` for `/afk` and `/afk list`, granted to everyone by default
- Permission `afkstatus.reload` for `/afk reload`, granted to operators by default
- Action bar message when a player goes AFK

### Changed
- The reload confirmation message now uses `mensajes.recargado` from `config.yml`
- Messages fall back to a default text if a key is missing from `config.yml`

### Fixed
- `/afk reload` could be used by any player

## [0.1.0] - 2026-12-20

First public beta.

### Added
- `/afk` command to toggle AFK status
- Server-wide message when a player goes AFK or comes back
- Damage protection for AFK players
- AFK status is removed when the player moves or leaves the server
- `/afk list` command to show AFK players
- `/afk reload` command to reload the configuration
- Configurable messages in `config.yml` with the `{cantidad}` placeholder

### Known limitations
- No permissions yet: every player can use all commands
- No automatic AFK detection yet
- Default messages are in Spanish only

[Unreleased]: https://github.com/ismaelmartinn/afkstatus/compare/v0.2.0...HEAD
[0.2.0]: https://github.com/ismaelmartinn/afkstatus/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/ismaelmartinn/afkstatus/releases/tag/v0.1.0