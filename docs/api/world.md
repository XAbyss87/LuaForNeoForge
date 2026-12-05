# World and entity functions

[All LuaLib functions](../lualibcore.md) · [Usage guide](../guides/items.md)

## Entity, item, and block helpers

| Function | Argument type | Return and failure behavior |
| --- | --- | --- |
| `getPlayerFromEntity(entity)` | Any value | The same `Player` or `nil` for other values |
| `getEntityName(entity)` | `Entity` | Display name as a string, including custom names. Falls back to `"NO DISPLAY NAME"` when absent. Invalid input raises an error. |
| `getEntityPosition(entity)` | `Entity` | New `Vector3` with world coordinates, or `nil` for a non-entity |
| `getEntityLevel(entity)` | `Entity` | The entity's `Level`, or `nil` for a non-entity |
| `getEntityTypeId(entity)` | `Entity` | Registry ID string such as `minecraft:cow`, or `nil` for a non-entity |
| `getItemIdFromStack(stack)` | `ItemStack` | Registry ID string, or `nil` for an empty stack or wrong type |
| `getItemStackByName(name)` | string | A new stack of one item, or `nil` for an invalid, unknown, or non-string name. Trims whitespace, ignores case, and defaults the namespace to `minecraft`. |
| `getBlockIdFromState(state)` | `BlockState` | Registry ID string, or `nil` for a non-state value |

Implementation · [Lua helpers](../../src/main/resources/abyss/LuaLib/LuaLibMiscHelpers.lua), [Kotlin lookups](../../src/main/code/abyss/api/MiscHelpersInterface.kt).

## Radius queries and Java lists

| Function | Arguments in order | Return |
| --- | --- | --- |
| `getEntitiesInRadius(blockPos, level, radius)` | `BlockPos`, `Level`, radius in blocks | Java list of alive entities within the radius of the center of the block. The query can include non-living entity types. |
| `getEntitiesInRadiusFromEntity(entity, radius)` | `Entity`, radius in blocks | Java list of alive `LivingEntity` objects within the radius of the source entity's position. Excludes the source and can include other players. |
| `javaListToTable(list)` | Java `List` | A new 1-based Lua table in list order. An empty list yields an empty table. Non-list input raises an error. |

Use a non-negative numeric radius and pass actual Minecraft objects. A query with no matches returns an empty Java list. The bridge exposes it as Lua `userdata`, which `ipairs` rejects. Convert the list before iterating. Java object entries such as entities remain usable from Lua. Java `null` entries become holes, and `ipairs` stops at the first hole.

```lua
local LuaLib = require("LuaLibCore")

LuaLib.newItem {
    name = "scanner",
    onUse = function(level, player, hand)
        local nearby = LuaLib.getEntitiesInRadiusFromEntity(player, 16)
        for _, entity in ipairs(LuaLib.javaListToTable(nearby)) do
            LuaLib.log(LuaLib.getEntityName(entity))
        end
    end
}
```

Implementation · [query wrappers](../../src/main/resources/abyss/LuaLib/LuaLibMiscHelpers.lua), [filters and list conversion](../../src/main/code/abyss/api/MiscHelpersInterface.kt).

## Vector3 and BlockPos

`require("Vector3")` supplies a vector type with `x`, `y`, `z`, and `magnitude` fields. Use the constructor or a conversion helper to create a vector. Treat fields as read-only because magnitude is computed when the vector is created and does not track later edits.

| Function or expression | Inputs and result |
| --- | --- |
| `Vector3.new(x, y, z)` | Three numbers → new vector |
| `Vector3.fromBlockPos(pos)` or `LuaLib.fromBlockPos(pos)` | Minecraft `BlockPos` → new vector using its integer coordinates |
| `vector:toBlockPos()` or `LuaLib.toBlockPos(vector)` | Vector → Minecraft `BlockPos`. Floors each coordinate, so `-1.2` becomes `-2`. |
| `a:add(b)` or `a + b` | Two vectors → new sum vector |
| `a:subtract(b)` or `a - b` | Two vectors → new difference vector |
| `a:cross(b)` | Two vectors → new cross-product vector |
| `a:dot(b)` | Two vectors → numeric dot product |
| `a:distanceTo(b)` | Two vectors → numeric straight-line distance, in blocks when using world coordinates |

Methods expecting a vector require an instance from this module. Passing a plain table where a vector is expected can raise an error.

```lua
local LuaLib = require("LuaLibCore")
local Vector3 = require("Vector3")

LuaLib.newBlock {
    name = "height_probe",
    onPlace = function(state, level, pos, oldState, movedByPiston)
        local above = LuaLib.fromBlockPos(pos) + Vector3.new(0, 1, 0)
        local stateAbove = level:getBlockState(above:toBlockPos())
        LuaLib.log(LuaLib.getBlockIdFromState(stateAbove))
    end
}
```

Implementation · [Vector3](../../src/main/resources/abyss/LuaLib/Vector3.lua), [BlockPos conversion](../../src/main/code/abyss/api/MiscHelpersInterface.kt).
