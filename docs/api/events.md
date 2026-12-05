# Events API

[All LuaLib functions](../lualibcore.md)

## Lifecycle and player events

| Helper | Callback arguments | When it runs |
| --- | --- | --- |
| `onRegisterEvent(callback)` | None | Before deferred registries attach to the mod event bus. Register content here. |
| `onStartEvent(callback)` | None | During common setup. The library also uses this phase to attach item and block listeners. |

Both lifecycle helpers take a function and return no value. Subscribe at script load time.

Use `Events:RegisterEvent(eventName, false, callback)` for the global player events below. The second argument selects the server dispatch channel for these events. Dimension IDs are strings such as `minecraft:overworld`.

| Event | Callback arguments in order |
| --- | --- |
| `onPlayerJoin` | `player: Player` |
| `onPlayerLeave` | `player: Player` |
| `onPlayerRespawn` | `player: Player`, `endConquered: boolean` |
| `onPlayerChangedDimension` | `player: Player`, `fromDimension: string`, `toDimension: string` |

```lua
local LuaLib = require("LuaLibCore")

Events:RegisterEvent("onPlayerJoin", false, function(player)
    LuaLib.clientMessage("Welcome!", player)
end)
```

Implementation · [lifecycle wrappers](../../src/main/resources/abyss/LuaLib/LuaLibEvents.lua), [global event dispatch](../../src/main/code/abyss/events/GlobalEvents.kt), [event registration](../../src/main/code/abyss/events/EventRegistry.kt).
