# LuaForNeoForge documentation

## Start here

[Quickstart](usage.md) builds a tiny Lua mod from scratch. It covers the loader metadata, script and asset layout, packaging, and an in-game check.

## Build something

| Guide | What you'll make |
| --- | --- |
| [Items and interactions](guides/items.md) | Upgrade the quickstart item to scan nearby entities and identify a clicked mob |
| [Blocks and world positions](guides/blocks.md) | Add a placeable block that reports the block above it |
| [Sounds and particles](guides/effects.md) | Make an item play a sound and spawn particles, with the exact asset paths |

## Look up a function

The [LuaLib function index](lualibcore.md) lists each public function by signature and links to its argument, option, and return-value documentation.

- [Content registration](api/registration.md)
- [Item and block callback signatures](api/callbacks.md)
- [Lifecycle and player events](api/events.md)
- [World, entity, list, and vector functions](api/world.md)
- [Sound and particle functions](api/effects.md)
- [Messages and logging](api/messages.md)

See [troubleshooting](troubleshooting.md) for runtime errors and [maintaining the docs](maintaining.md) when changing the framework API.
