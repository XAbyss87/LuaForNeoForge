# Using LuaForNeoForge

LuaForNeoForge is experimental and targets Minecraft 1.21.1 with NeoForge. APIs may change and features may be incomplete.

## Build and install

Use JDK 21 and run `./gradlew build` (or `gradlew.bat build` on Windows). The provider JAR is generated in `build/libs`. Install it and Kotlin for Forge 5.13.0 in a compatible NeoForge instance's `mods` directory. The LuaJIT runtime is bundled in the provider JAR.

## Create a Lua mod

A Lua mod is a JAR whose root contains metadata and a `Lua` directory:

```text
META-INF/neoforge.mods.toml
Lua/mod.lua
assets/example/lang/en_us.json
```

For example, use this metadata in `META-INF/neoforge.mods.toml`:

```toml
modLoader = "luafml"
loaderVersion = "[0.1,)"
license = "All Rights Reserved"

[[mods]]
modId = "example"
version = "1.0.0"
displayName = "Example Lua Mod"
```

Put the following in `Lua/mod.lua`:

```lua
local LuaLib = require("LuaLibCore")

LuaLib.newItem {
    name = "ruby",
    onUse = function(level, player, hand)
        LuaLib.log("Ruby used")
    end
}
```

Package the **contents** of the mod directory into a JAR, so `META-INF` and `Lua` are at its root, and place the JAR in the instance's `mods` directory. The loader reads `.lua` files under `Lua` recursively in sorted path order. Register content while scripts load or in an `onRegisterEvent` callback, before the registry event. Add the usual Minecraft assets, such as item models, textures and translations, under `assets/<modId>/`; see the bundled `luatest` directory for an example.

## Lua helpers

For examples and lifecycle details, see the [LuaLibCore guide](lualibcore.md).

`require("LuaLibCore")` provides:

- `newItem { name = "...", onUse = function(level, player, hand) ... end, onInteractLivingEntity = function(stack, player, target, hand) ... end }`
- `newBlock { name = "...", onPlace = function(state, level, pos, oldState, movedByPiston) ... end, onBroken = function(...) ... end, blockItem = true }`
- `newCreativeTab { name = "...", title = "itemGroup.example.tab" }`. An optional `icon` accepts an `ItemStack`; the default is a diamond.
- `log(text)`, `clientMessage(text, player)`, and `serverMessage(text)`. The latter sends a server-side system message, not a player broadcast.
- `onRegisterEvent(function() ... end)` and `onStartEvent(function() ... end)` for lifecycle callbacks.

The `onBroken` callback is invoked from the block removal hook, including replacement, not only player breakage. Item callbacks run on the server side. The creative tab title is a translation key.

Names and the creative tab title are required. Callbacks are optional; `blockItem` defaults to `false`. Item and block constructors return deferred registry handles.

## Try the included example

Run `./gradlew luaTestJar` to package `luatest` as `build/libs/luatest.jar`, then install it alongside the provider. Its script, metadata, and assets show a small mod layout. The `deployMod` and `deployLuaTest` Gradle tasks copy their respective JARs to a Prism Launcher mods directory; override it with `-PprismModsDirectory=/path/to/mods`.
