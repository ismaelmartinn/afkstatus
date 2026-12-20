# Changelog

All notable changes to AfkStatus will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Planned
- Permissions for `/afk` and `/afk reload`
- Automatic AFK after a configurable period of inactivity
- `[AFK]` tag in the tab list
- Action bar reminder while AFK
- Colored messages with MiniMessage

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

[Unreleased]: https://github.com/ismaelmartinn/AfkStatus/compare/v0.1.0...HEAD
[0.1.0]: https://github.com/ismaelmartinn/AfkStatus/releases/tag/v0.1.0

