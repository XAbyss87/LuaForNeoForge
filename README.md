# LuaForNeoForge

LuaForNeoForge is an experimental Lua language provider for Minecraft NeoForge. Written in Kotlin, it lets mod authors package Lua scripts as NeoForge mods and use a small helper library to register content and respond to game events.

> **Work in progress:** LuaForNeoForge is in early development and is not ready for use yet. Features may be incomplete or unstable, and APIs and implementation details can change without notice. The current target is Minecraft 1.21.1.

## What it does

- Loads Lua scripts from a mod JAR and gives each mod its own environment.
- Registers items, blocks, optional block items, creative tabs, sounds, and particles through `LuaLibCore`.
- Connects Lua callbacks to item interactions, block placement and removal, and mod lifecycle events.
- Provides helpers for logging and sending player or server messages.
- Bundles a LuaJIT runtime with the language provider.

## Documentation

- [Documentation home](docs/README.md) for the quickstart and guides.
- [LuaLib function index](docs/lualibcore.md) for available functions and callbacks.

## License

LuaForNeoForge is licensed under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE) for additional notices.
