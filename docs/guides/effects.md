# Add sound and particles to an item

[Documentation home](../README.md) · [Sound and particle functions](../api/effects.md) · [Registration options](../api/registration.md)

Start with the [quickstart mod](../usage.md). This version makes the ruby play a chime and spawn particles near eye level when used.

## Register the effects and play them from the item callback

Replace the quickstart's `Lua/mod.lua` with this script.

```lua
local LuaLib = require("LuaLibCore")
local Vector3 = require("Vector3")

LuaLib.onRegisterEvent(function()
    local chime = LuaLib.newSound { name = "chime" }
    local sparkle = LuaLib.newParticle { name = "sparkle", scale = 2 }

    LuaLib.newItem {
        name = "ruby",
        onUse = function(level, player, hand)
            local position = LuaLib.getEntityPosition(player)
            LuaLib.playSound {
                sound = chime,
                level = level,
                position = position
            }
            LuaLib.spawnParticle {
                particle = sparkle,
                level = level,
                position = position + Vector3.new(0, 1.5, 0),
                count = 12,
                xOffset = 0.5,
                yOffset = 0.3,
                zOffset = 0.5
            }
        end
    }
end)
```

The sound and particle registrations return handles. The `onUse` function captures them and uses them after registration, when a player activates the item. Its default server-side setting lets the server send the effects to nearby clients.

The particle handle identifies the registered type. Each client binds a sprite provider to that type and uses it to create the visible particle when a spawn arrives. In this example the provider doubles the rendered size. Set `scale` in `newParticle` for the entire type, and use `spawnParticle` to set the position, count, and motion for each spawn.

## Give the effects assets

Create `assets/example/sounds.json`. Copy the [sample OGG](../../luatest/assets/luatest/sounds/testsound.ogg) to `assets/example/sounds/chime.ogg`, or use an OGG of your own at that path.

```json
{
  "chime": {
    "sounds": ["example:chime"]
  }
}
```

Create `assets/example/particles/sparkle.json`. Put a PNG at `assets/example/textures/particle/sparkle.png`. For a quick check, copy the [ruby texture](../../luatest/assets/luatest/textures/item/ruby.png) to that path.

```json
{
  "textures": ["example:sparkle"]
}
```

## Try the effects

[Repackage and reinstall](../usage.md#3-package-and-try-the-item), run `/give @s example:ruby`, and right-click in air. Look for particles around the player and listen for the chime. If the sound is silent, check the Blocks volume setting and make sure the sound key, namespace, and OGG path match. If the particle has a missing texture, check the sprite ID and the singular `textures/particle/` directory.

### Trace a particle in the log

With debug logging enabled, search `logs/debug.log` for the particle ID, such as `example:sparkle`. The registration message shows the configured scale and the client provider message shows the scale the renderer received. During gameplay, look for a server send with a recipient count, a local client spawn, or a skip with the requested and actual logical sides. For a dedicated server, check the connected client's log for the sprite provider message.

### Try the bundled test mod

Run `./gradlew luaTestJar` and install `build/libs/luatest.jar` alongside the provider. In a test world, run `/give @s luatest:ruby` and right-click in air. The server plays the sound at the player and spawns a particle at each nearby target before killing it. With no targets nearby, you hear only the sound. The target query excludes the user and can include other players. [Test mod script](../../luatest/Lua/mod.lua)
