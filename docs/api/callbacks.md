# Item and block callbacks

[All LuaLib functions](../lualibcore.md) · [Item guide](../guides/items.md) · [Block guide](../guides/blocks.md)

## Item callbacks

Pass callbacks as keys in the `newItem` options table. Each callback defaults to the logical server. The bridge discards all Lua return values and the item wrapper determines the Minecraft result.

| Callback signature | Arguments in order | When it fires and Minecraft result |
| --- | --- | --- |
| `onUse(level, player, hand)` | `Level`, `Player`, `InteractionHand` | Ordinary use, such as right-clicking in air. Returns success with the held stack. |
| `onUseOnBlock(context)` | `UseOnContext` | Item use on a block. Read the level with `context:getLevel()`, position with `context:getClickedPos()`, and optional player with `context:getPlayer()`. The base item result applies, so ordinary use can follow. |
| `onHitEntity(stack, target, attacker)` | `ItemStack`, `LivingEntity`, `LivingEntity` | Item hit via Minecraft's `hurtEnemy` hook. The base item result applies. |
| `onInteractLivingEntity(stack, player, target, hand)` | Held `ItemStack`, `Player`, `LivingEntity`, `InteractionHand` | Item interaction with a living entity. Returns `InteractionResult.SUCCESS`. |

```lua
local LuaLib = require("LuaLibCore")

LuaLib.newItem {
    name = "inspector",
    eventSides = { onUseOnBlock = true },
    onUseOnBlock = function(context)
        local pos = context:getClickedPos()
        LuaLib.log("Clicked block at height " .. pos:getY())
    end,
    onInteractLivingEntity = function(stack, player, target, hand)
        LuaLib.clientMessage(LuaLib.getEntityName(target), player)
    end
}
```

`eventSides` filters calls to hooks that Minecraft actually invokes on that side. For example, selecting the client for a server-only hook does not create a client event.

Implementation · [LuaItem hooks](../../src/main/code/abyss/content/LuaItem.kt), [side filter](../../src/main/code/abyss/events/LuaEvent.kt).

## Block callbacks

Pass callbacks as keys in the `newBlock` options table. All four run on the logical server. The bridge discards Lua return values.

| Callback signature | Arguments in order | When it fires and Minecraft result |
| --- | --- | --- |
| `onPlace(state, level, pos, oldState, movedByPiston)` | `BlockState`, `Level`, `BlockPos`, previous `BlockState`, boolean | Placement via Minecraft's `onPlace` hook. No result. |
| `onBroken(state, level, pos, replacementState, movedByPiston)` | Removed `BlockState`, `Level`, `BlockPos`, replacement `BlockState`, boolean | Removal via `onRemove`, including replacement. No result. |
| `onUseWithoutItem(state, level, pos, player, hit)` | `BlockState`, `Level`, `BlockPos`, `Player`, `BlockHitResult` | Block interaction via Minecraft's `useWithoutItem` hook. Uses the base block result. |
| `onPlayerWillDestroy(level, pos, state, player)` | `Level`, `BlockPos`, `BlockState`, `Player` | Player destruction before removal. Uses the base block's returned state. |

```lua
local LuaLib = require("LuaLibCore")

LuaLib.newBlock {
    name = "ruby_block",
    blockItem = true,
    onPlace = function(state, level, pos, oldState, movedByPiston)
        LuaLib.log("Ruby block placed at height " .. pos:getY())
    end
}
```

Implementation · [LuaBlock hooks](../../src/main/code/abyss/content/LuaBlock.kt), [callback registration](../../src/main/resources/abyss/LuaLib/LuaLibRegistries.lua).
