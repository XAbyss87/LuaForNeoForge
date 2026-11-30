## Development Status

**LuaForNeoForge is currently in early development and is not ready for use.**

The project aims to provide a Lua-based modding framework for Minecraft NeoForge written in Kotlin, allowing developers to create mods using Lua instead of Java or Kotlin.

APIs, internal architecture, and implementation details are subject to change without notice. Features may be incomplete, unstable, or undocumented.

Currently, I am only targeting 1.21.1.

### Lua content registration

Require `LuaLibCore` from a mod script and register content while the script is loading, before NeoForge's registry event:

```lua
local LuaLib = require("LuaLibCore")

local ruby = LuaLib.newItem {
    name = "ruby",
    onUse = function(level, player, hand)
        API:log("Ruby used")
    end
}

local rubyBlock = LuaLib.newBlock {
    name = "ruby_block",
    onPlace = function(state, level, pos, oldState, movedByPiston)
        API:log("Ruby block placed")
    end,
    blockItem = true
}
```

Item and block constructors take an options table with a required `name`. Item callbacks (`onUse` and `onInteractLivingEntity`) and block callbacks (`onPlace` and `onBroken`) are optional. `blockItem` is also optional and defaults to `false`. Each returns its deferred registry handle.

Create a creative tab with a required `name` and translation-key `title`. The optional `icon` defaults to a diamond when omitted:

```lua
LuaLib.newCreativeTab {
    name = "gems",
    title = "itemGroup.luatest.gems"
}
```

To use a custom icon, pass an `ItemStack`:

```lua
LuaLib.newCreativeTab {
    name = "ruby_gems",
    title = "itemGroup.luatest.ruby_gems",
    icon = ItemStack(Items.EMERALD)
}
```

Register the tab while the mod script is loading, before NeoForge's registry event, just like items and blocks.

Use the message helpers to send a message to a specific client or to the server:

```lua
LuaLib.clientMessage("Hello player", player)
LuaLib.serverMessage("Server ready")
```

`clientMessage` takes the target player. `serverMessage` sends a server-side system message; it does not broadcast to players.

For setup, packaging, and a concise API overview, see the [usage guide](docs/usage.md).
