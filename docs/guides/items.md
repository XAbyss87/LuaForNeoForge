# Make an item respond to interactions

[Documentation home](../README.md) · [Item options](../api/registration.md#newitem) · [Item callback signatures](../api/callbacks.md#item-callbacks)

Start with the [quickstart mod](../usage.md). This guide keeps its ruby model and translation and changes what the ruby does.

## Replace the ruby script

Replace `Lua/mod.lua` with this script. A use in air counts nearby living entities. A right-click on a living entity shows its name and type.

```lua
local LuaLib = require("LuaLibCore")

LuaLib.onRegisterEvent(function()
    LuaLib.newItem {
        name = "ruby",
        stackSize = 16,
        onUse = function(level, player, hand)
            local nearby = LuaLib.getEntitiesInRadiusFromEntity(player, 16)
            local entities = LuaLib.javaListToTable(nearby)
            LuaLib.clientMessage("Nearby living entities: " .. #entities, player)
        end,
        onInteractLivingEntity = function(stack, player, target, hand)
            local name = LuaLib.getEntityName(target)
            local typeId = LuaLib.getEntityTypeId(target)
            if typeId then
                LuaLib.clientMessage(name .. " (" .. typeId .. ")", player)
            end
        end
    }
end)
```

`onRegisterEvent` queues the item during startup. The functions stored in `onUse` and `onInteractLivingEntity` run later, when a player interacts. The framework supplies `level`, `player`, and the other arguments at that point. These callbacks run on the logical server by default, including in single-player.

The radius query returns a Java list. Convert it before using Lua's length operator or `ipairs`. The source player is excluded, and the search can include other players. See [world and entity functions](../api/world.md#radius-queries-and-java-lists).

## Try both interactions

1. [Repackage the mod](../usage.md#3-package-and-try-the-item), replace its JAR, and restart Minecraft.
2. Run `/give @s example:ruby`. Hold the ruby and right-click in air. Look for the count in chat. Repeat with a nearby cow and in an area without mobs.
3. Right-click the cow with the ruby. Look for its name and `minecraft:cow` in chat.

To act on each result individually, loop over `entities` with `for _, entity in ipairs(entities) do ... end`. For interactions aimed at a block, use [`onUseOnBlock(context)`](../api/callbacks.md#item-callbacks) and read the clicked position with `context:getClickedPos()`.
