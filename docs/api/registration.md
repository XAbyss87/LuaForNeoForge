# Content registration

[All LuaLib functions](../lualibcore.md) · [Usage guide](../guides/items.md)

## Registration options

Call registration functions while scripts load or inside `onRegisterEvent`. Use a lowercase registry path for `name`, such as `ruby` or `polished_ruby`. The loader supplies your mod ID as the namespace. Item, block, sound, and particle calls return deferred registry handles. Save the handle during registration and wait until common setup or gameplay to resolve it with `:get()`.

### newItem

```lua
local LuaLib = require("LuaLibCore")
local ruby = LuaLib.newItem {
    name = "ruby",
    stackSize = 16,
    customModelData = 1,
    enchantmentGlintOverride = true
}
```

Returns a `DeferredItem<LuaItem>`.

| Field | Type | Required | Default | Accepted values |
| --- | --- | --- | --- | --- |
| `name` | string | Yes | — | Registry path |
| `stackSize` | integer | No | `64` | 1–99. Setting durability sets the stack size to 1. |
| `durability` | integer | No | No durability | Positive maximum damage |
| `fireResistant` | boolean | No | `false` | `true` protects the dropped item from fire and lava |
| `rarity` | string | No | `"common"` | `common`, `uncommon`, `rare`, or `epic`, case-insensitive |
| `noRepair` | boolean | No | `false` | `true` marks the item as non-repairable |
| `craftRemainder` | `ItemStack` | No | None | A non-empty stack, such as `LuaLib.getItemStackByName("minecraft:bucket")`. Crafting leaves one of that item. The supplied stack's count and components are ignored. |
| `unbreakable` | boolean | No | `false` | `true` prevents durability loss and adds the Unbreakable tooltip |
| `enchantmentGlintOverride` | boolean | No | Normal glint behavior | `true` forces the glint. `false` suppresses it. |
| `customModelData` | integer | No | None | Value matched by a `custom_model_data` predicate in the item's model JSON |
| `onUse`, `onUseOnBlock`, `onHitEntity`, `onInteractLivingEntity` | function | No | No listener | See [item callbacks](callbacks.md#item-callbacks) |
| `eventSides` | table | No | Server for all callbacks | Keys are item callback names. `true` selects the logical client. `false` or an omitted key selects the logical server. |

### newBlock

```lua
local LuaLib = require("LuaLibCore")
local rubyBlock = LuaLib.newBlock {
    name = "ruby_block",
    blockItem = true,
    destroyTime = 2.5,
    explosionResistance = 6,
    lightLevel = 8
}
```

Returns a `DeferredBlock<LuaBlock>`.

| Field | Type | Required | Default | Accepted values |
| --- | --- | --- | --- | --- |
| `name` | string | Yes | — | Registry path |
| `blockItem` | boolean | No | `false` | `true` registers an item form with the same path |
| `strength` | number | No | `0` | Sets both breaking hardness and blast resistance. The individual fields below take precedence. |
| `destroyTime` | number | No | `strength`, or `0` | Breaking hardness. `0` breaks instantly and `-1` prevents normal mining. |
| `explosionResistance` | number | No | `strength`, or `0` | Blast resistance. Minecraft treats negative values as zero. |
| `lightLevel` | integer | No | `0` | Constant light emission from `0` to `15` |
| `friction` | number | No | `0.6` | Ground friction coefficient. Higher values make the surface more slippery. |
| `speedFactor` | number | No | `1.0` | Movement speed multiplier |
| `jumpFactor` | number | No | `1.0` | Jump strength multiplier |
| `requiresCorrectToolForDrops` | boolean | No | `false` | `true` requires a suitable tool for drops. Supply the relevant mining tags and a loot table. |
| `noCollision` | boolean | No | `false` | `true` disables entity collision and face occlusion |
| `noOcclusion` | boolean | No | `false` | `true` disables face occlusion |
| `noLootTable` | boolean | No | `false` | `true` disables block loot |
| `replaceable` | boolean | No | `false` | `true` allows placement to replace the block |
| `onPlace`, `onBroken`, `onUseWithoutItem`, `onPlayerWillDestroy` | function | No | No listener | See [block callbacks](callbacks.md#block-callbacks) |

### newCreativeTab

```lua
local LuaLib = require("LuaLibCore")
LuaLib.newCreativeTab { name = "gems", title = "itemGroup.example.gems" }
```

Returns no value. The tab includes a search bar and uses the mod's registered items and blocks. Define the title key in `assets/<modId>/lang/en_us.json`.

| Field | Type | Required | Default | Accepted values |
| --- | --- | --- | --- | --- |
| `name` | string | Yes | — | Registry path |
| `title` | string | Yes | — | Translation key |
| `icon` | `ItemStack` | No | Diamond stack | An item stack, for example from [getItemStackByName](world.md#entity-item-and-block-helpers) |

### newSound

```lua
local LuaLib = require("LuaLibCore")
local chime = LuaLib.newSound { name = "chime" }
```

Returns a deferred `SoundEvent` handle. For this example, define `chime` in `assets/<modId>/sounds.json` and supply the referenced file under `assets/<modId>/sounds/`. See the bundled [sound definition](../../luatest/assets/luatest/sounds.json).

| Field | Type | Required | Default | Accepted values |
| --- | --- | --- | --- | --- |
| `name` | string | Yes | — | Registry path |
| `range` | number | No | Variable range | A fixed range in blocks |

### newParticle

```lua
local LuaLib = require("LuaLibCore")
local sparkle = LuaLib.newParticle { name = "sparkle", scale = 2 }
```

Returns a deferred `SimpleParticleType` handle for [spawnParticle](effects.md#spawnparticle). The type is registered on both physical distributions, and NeoForge binds its sprite provider on the client. Supply `assets/<modId>/particles/sparkle.json` with a `textures` array of namespaced sprite IDs such as `"<modId>:sparkle"` and place the PNG under `assets/<modId>/textures/particle/`. The provider uses the listed sprites over the particle's lifetime.

| Field | Type | Required | Default | Accepted values |
| --- | --- | --- | --- | --- |
| `name` | string | Yes | — | Registry path |
| `limiter` | boolean | No | `false` | `true` sets Minecraft's particle type limiter override |
| `scale` | number | No | `1` | A positive, finite size multiplier for every instance of this particle type. For example, `2` doubles the default rendered width and height. |

Implementation · [Lua registry wrappers](../../src/main/resources/abyss/LuaLib/LuaLibRegistries.lua), [registry API](../../src/main/code/abyss/api/RegistryInterface.kt), [registration and item property parsing](../../src/main/code/abyss/registry/RegistrationHandler.kt), [client particle binding](../../src/main/code/abyss/client/particle/ParticleProviders.kt).
