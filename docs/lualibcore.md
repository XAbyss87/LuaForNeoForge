# LuaLibCore usage

`LuaLibCore` is the helper library supplied to Lua mods. See the [usage guide](usage.md) for installation and packaging. The project is experimental and targets Minecraft 1.21.1.

Load the library at the top of a script:

```lua
local LuaLib = require("LuaLibCore")
```

## Register content

Register items, blocks and creative tabs while the script loads or inside `onRegisterEvent`. Names must be non-empty strings. Item and block constructors return deferred registry handles; don't assume the underlying object is available immediately.

```lua
LuaLib.onRegisterEvent(function()
    local ruby = LuaLib.newItem {
        name = "ruby",
        onUse = function(level, player, hand)
            LuaLib.clientMessage("Ruby used!", player)
        end,
        onInteractLivingEntity = function(stack, player, target, hand)
            LuaLib.clientMessage(target:getName():getString(), player)
        end
    }

    LuaLib.newBlock {
        name = "ruby_block",
        blockItem = true,
        onPlace = function(state, level, pos, oldState, movedByPiston)
            LuaLib.log("Ruby block placed")
        end,
        onBroken = function(state, level, pos, newState, movedByPiston)
            LuaLib.log("Ruby block removed")
        end
    }

    LuaLib.newCreativeTab {
        name = "gems",
        title = "itemGroup.example.gems"
    }
end)
```

All callbacks are optional. Item callbacks run on the server side. `onBroken` follows the block removal hook and can also run when a block is replaced. `blockItem` defaults to `false`; set it to `true` to register an item for the block.

The creative tab's `title` is a translation key. Define it in `assets/example/lang/en_us.json`, replacing `example` with your mod ID:

```json
{
  "itemGroup.example.gems": "Gems"
}
```

The tab uses a diamond icon by default. An optional `icon` field accepts a Minecraft `ItemStack`. Models, textures, and item translations must also be supplied as Minecraft assets.

## Messages and logging

```lua
LuaLib.log("Loading example mod")
LuaLib.clientMessage("Hello!", player)
LuaLib.serverMessage("Server message")
```

`clientMessage` requires a player, such as one passed to an item callback. `serverMessage` sends a system message to the server, not a broadcast to players; it has no effect when no server is available.

## Lifecycle callbacks

```lua
LuaLib.onRegisterEvent(function()
    -- Register content here.
end)

LuaLib.onStartEvent(function()
    LuaLib.log("Common setup started")
end)
```

`onRegisterEvent` runs before deferred registers are attached to the mod event bus. `onStartEvent` runs during common setup. Content callbacks supplied to `newItem` and `newBlock` are attached during startup by the library.
