# Sound and particle functions

[All LuaLib functions](../lualibcore.md) · [Usage guide](../guides/effects.md)

## Sound and particles

Both functions take one options table and return no value. Call them after the effect's registry handle has bound, for example in a gameplay callback.

### playSound

| Field | Type | Required | Default | Meaning |
| --- | --- | --- | --- | --- |
| `sound` | Sound handle | Yes | — | Bound handle returned by [newSound](registration.md#newsound) |
| `level` | `Level` | Yes | — | Logical server level |
| `position` | `Vector3` | Yes | — | World coordinates |
| `volume` | number | No | `1.0` | Playback volume |
| `pitch` | number | No | `1.0` | Playback pitch |

Broadcasts the sound from the server using Minecraft's blocks sound category. Missing required fields, an invalid position, a client level, or an unbound sound raises an error.

### spawnParticle

| Field | Type | Required | Default | Meaning |
| --- | --- | --- | --- | --- |
| `particle` | Particle handle | Yes | — | Bound handle from [newParticle](registration.md#newparticle) |
| `level` | `Level` | Yes | — | Level on the selected logical side |
| `position` | `Vector3` | Yes | — | World coordinates |
| `count` | integer | No | `1` | Use a positive count or `0` for single-particle velocity mode |
| `xOffset`, `yOffset`, `zOffset` | number | No | `0.0` each | Position spread for positive counts, velocity direction for count `0` |
| `speed` | number | No | `0.0` | Velocity scale. With count `0`, each velocity component passed to the particle provider is its offset multiplied by `speed`. |
| `clientSide` | boolean | No | `false` | `false` broadcasts from the server, `true` spawns locally on the client |

Pass the handle returned by `newParticle` directly. The Kotlin API resolves it when spawning. Missing required fields, an invalid position, or an unbound particle raises an error. With a valid handle, a level on the opposite logical side causes the spawn to be skipped. Use `clientSide = true` from a callback that already runs on the logical client.

```lua
local LuaLib = require("LuaLibCore")
local chime = LuaLib.newSound { name = "chime" }
local sparkle = LuaLib.newParticle { name = "sparkle" }

LuaLib.newItem {
    name = "chime_wand",
    onUse = function(level, player, hand)
        local position = LuaLib.getEntityPosition(player)
        LuaLib.playSound { sound = chime, level = level, position = position }
        LuaLib.spawnParticle { particle = sparkle, level = level, position = position }
    end
}
```

Implementation · [effect wrappers](../../src/main/resources/abyss/LuaLib/LuaLibMiscHelpers.lua), [sound playback](../../src/main/code/abyss/api/SoundInterface.kt), [particle spawning](../../src/main/code/abyss/api/ParticleInterface.kt).
