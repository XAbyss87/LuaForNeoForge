# Add a block and read the world around it

[Documentation home](../README.md) · [Block options](../api/registration.md#newblock) · [Block callback signatures](../api/callbacks.md#block-callbacks)

Start with the [quickstart mod](../usage.md). Add a ruby block that logs the type of block directly above it when placed.

## Register the block

Save this as `Lua/blocks.lua` next to `Lua/mod.lua`. The loader runs both files. `blockItem = true` gives the block an item form that you can hold and place.

```lua
local LuaLib = require("LuaLibCore")
local Vector3 = require("Vector3")

LuaLib.onRegisterEvent(function()
    LuaLib.newBlock {
        name = "ruby_block",
        blockItem = true,
        onPlace = function(state, level, pos, oldState, movedByPiston)
            local above = LuaLib.fromBlockPos(pos) + Vector3.new(0, 1, 0)
            local aboveState = level:getBlockState(above:toBlockPos())
            LuaLib.log("Above ruby block: " .. LuaLib.getBlockIdFromState(aboveState))
        end
    }
end)
```

The callback supplies the placed block's Java `BlockPos` and its `Level`. Convert the position to a Lua vector to add an offset, then convert it back before calling Minecraft's `level:getBlockState` method. See [vector and position methods](../api/world.md#vector3-and-blockpos).

## Add the block assets

Create these three files under `assets/example/`. The models reuse the vanilla emerald block texture.

`blockstates/ruby_block.json`

```json
{
  "variants": {
    "": { "model": "example:block/ruby_block" }
  }
}
```

`models/block/ruby_block.json`

```json
{
  "parent": "minecraft:block/cube_all",
  "textures": {
    "all": "minecraft:block/emerald_block"
  }
}
```

`models/item/ruby_block.json`

```json
{
  "parent": "example:block/ruby_block"
}
```

Add `"block.example.ruby_block": "Ruby Block"` to the existing `lang/en_us.json` object alongside the ruby item's translation.

## Try placing the block

[Repackage and reinstall](../usage.md#3-package-and-try-the-item), then run `/give @s example:ruby_block`. Place it on open ground and look for `Above ruby block: minecraft:air` in `logs/latest.log`. Place another one directly below a stone block and look for `minecraft:stone`.

Use `onPlayerWillDestroy` if you need the player responsible for breaking the block. Use `onBroken` to respond to the general removal hook, which also covers replacement. Their [callback signatures](../api/callbacks.md#block-callbacks) differ.
