# LuaForNeoForge quickstart

Build a Lua mod that adds a ruby item and logs a message when you use it. The project targets Minecraft 1.21.1 with NeoForge.

## 1. Install the provider

Use JDK 21 and run `./gradlew build` from the project root. On Windows, use `gradlew.bat build`. Install the provider JAR from `build/libs` and Kotlin for Forge 5.13.0 in your Minecraft instance's `mods` directory. The provider bundles LuaJIT.

## 2. Create the mod files

Create a directory named `example` with this layout.

```text
example/
├── META-INF/
│   └── neoforge.mods.toml
├── Lua/
│   └── mod.lua
└── assets/
    └── example/
        ├── lang/
        │   └── en_us.json
        └── models/
            └── item/
                └── ruby.json
```

Put this metadata in `META-INF/neoforge.mods.toml`. Use the same mod ID in the assets path and the item ID.

```toml
modLoader = "luafml"
loaderVersion = "[0.5]"
license = "All Rights Reserved"

[[mods]]
modId = "example"
version = "1.0.0"
displayName = "Example Lua Mod"
```

Put this script in `Lua/mod.lua`. The loader reads lowercase `.lua` files under `Lua/` recursively in sorted path order.

```lua
local LuaLib = require("LuaLibCore")

LuaLib.onRegisterEvent(function()
    LuaLib.newItem {
        name = "ruby",
        stackSize = 16,
        onUse = function(level, player, hand)
            LuaLib.log("Ruby used")
        end
    }
end)
```

Put this model in `assets/example/models/item/ruby.json`. It uses the vanilla emerald texture so the example works without its own PNG.

```json
{
  "parent": "minecraft:item/generated",
  "textures": {
    "layer0": "minecraft:item/emerald"
  }
}
```

Put this translation in `assets/example/lang/en_us.json`.

```json
{
  "item.example.ruby": "Ruby"
}
```

## 3. Package and try the item

Run this from inside the `example` directory.

```sh
jar --create --file ../example.jar META-INF Lua assets
```

Copy `example.jar` into the instance's `mods` directory and launch the game. In a world with commands enabled, enter `/give @s example:ruby`. Hold the item and right-click in air. Check the instance's `logs/latest.log` for `Ruby used`.

- If `/give` cannot find the item, open the JAR and check that `META-INF`, `Lua`, and `assets` are at the root. Check the logs for a loader or registration error.
- If the item exists but the message is missing, check that the script uses `onUse` and that you right-clicked in air with the ruby held. Use the [item callback reference](api/callbacks.md#item-callbacks) to match the hook to the interaction you want.

## Where to go next

- [Build an item that scans nearby entities](guides/items.md).
- [Add a placeable block and inspect what's above it](guides/blocks.md).
- [Add sound and particles to an item](guides/effects.md).
- [Look up any LuaLib function](lualibcore.md) or [diagnose a common problem](troubleshooting.md).

## Trust and Lua restrictions

The loader exposes a limited set of Lua libraries and bundled modules. Lua mods still receive Java-backed API and game objects, and the provider supplies no process isolation or resource limits. Install only mods you trust.
