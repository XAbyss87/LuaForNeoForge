# LuaLib function index

`LuaLibCore` is the mod-facing library. Load it at the top of each script.

```lua
local LuaLib = require("LuaLibCore")
```

Use a dot for library calls, such as `LuaLib.getEntityPosition(player)`. Use a colon for methods on objects, such as `pos:getY()` on a Minecraft `BlockPos` or `vector:toBlockPos()` on a Lua vector. A function documented with an `options` argument takes one table of named fields.

```lua
local LuaLib = require("LuaLibCore")
LuaLib.newItem { name = "ruby", stackSize = 16 }
```

## Register content

| Function | Use it to |
| --- | --- |
| [`LuaLib.newItem(options)`](api/registration.md#newitem) | Register an item with optional interaction callbacks |
| [`LuaLib.newBlock(options)`](api/registration.md#newblock) | Register a block, optionally with an item form |
| [`LuaLib.newCreativeTab(options)`](api/registration.md#newcreativetab) | Add a creative tab for the mod's content |
| [`LuaLib.newSound(options)`](api/registration.md#newsound) | Register a sound and get its handle |
| [`LuaLib.newParticle(options)`](api/registration.md#newparticle) | Register a simple particle and get its handle |

## Respond to events

| Function or callback group | Use it to |
| --- | --- |
| [`LuaLib.onRegisterEvent(callback)`](api/events.md#lifecycle-and-player-events) | Register content during the registration phase |
| [`LuaLib.onStartEvent(callback)`](api/events.md#lifecycle-and-player-events) | Run code during common setup |
| [Item callbacks](api/callbacks.md#item-callbacks) | Handle item use, use on a block, hits, or entity interactions |
| [Block callbacks](api/callbacks.md#block-callbacks) | Handle placement, removal, block interactions, or player destruction |
| [`Events:RegisterEvent(eventName, isClientSide, callback)`](api/events.md#lifecycle-and-player-events) | Subscribe to global events such as player join or dimension change |

## Work with game objects

| Function | Use it to |
| --- | --- |
| [`LuaLib.getPlayerFromEntity(entity)`](api/world.md#entity-item-and-block-helpers) | Check whether an entity is a player |
| [`LuaLib.getEntityName(entity)`](api/world.md#entity-item-and-block-helpers) | Read an entity's display name |
| [`LuaLib.getEntityPosition(entity)`](api/world.md#entity-item-and-block-helpers) | Get its location as a `Vector3` |
| [`LuaLib.getEntityLevel(entity)`](api/world.md#entity-item-and-block-helpers) | Get its current level |
| [`LuaLib.getEntityTypeId(entity)`](api/world.md#entity-item-and-block-helpers) | Get an entity type ID such as `minecraft:cow` |
| [`LuaLib.getItemIdFromStack(stack)`](api/world.md#entity-item-and-block-helpers) | Get the registry ID for a held item |
| [`LuaLib.getItemStackByName(name)`](api/world.md#entity-item-and-block-helpers) | Get an item stack by registry ID |
| [`LuaLib.getBlockIdFromState(state)`](api/world.md#entity-item-and-block-helpers) | Get a block's registry ID |
| [`LuaLib.getEntitiesInRadius(blockPos, level, radius)`](api/world.md#radius-queries-and-java-lists) | Find entities around a block position |
| [`LuaLib.getEntitiesInRadiusFromEntity(entity, radius)`](api/world.md#radius-queries-and-java-lists) | Find other living entities around an entity |
| [`LuaLib.javaListToTable(list)`](api/world.md#radius-queries-and-java-lists) | Copy a Java list into a Lua table for `ipairs` |
| [`LuaLib.fromBlockPos(pos)`](api/world.md#vector3-and-blockpos) | Convert a block position to a vector |
| [`LuaLib.toBlockPos(vector)`](api/world.md#vector3-and-blockpos) | Convert a vector to a block position |
| [`Vector3` methods](api/world.md#vector3-and-blockpos) | Add, subtract, cross, dot, or measure distance between vectors |

## Effects and messages

| Function | Use it to |
| --- | --- |
| [`LuaLib.playSound(options)`](api/effects.md#playsound) | Play a registered sound at a world position |
| [`LuaLib.spawnParticle(options)`](api/effects.md#spawnparticle) | Spawn a registered particle at a world position |
| [`LuaLib.log(text)`](api/messages.md#messages-and-logging) | Write to the provider log |
| [`LuaLib.clientMessage(text, player)`](api/messages.md#messages-and-logging) | Send a chat message to one player |
| [`LuaLib.serverMessage(text)`](api/messages.md#messages-and-logging) | Send a system message to the server |

For complete examples, start at the [documentation home](README.md).
