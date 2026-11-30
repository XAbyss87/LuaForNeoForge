# LuaForNeoForge

LuaForNeoForge is an experimental Lua language provider for Minecraft NeoForge. Written in Kotlin, it lets mod authors package Lua scripts as NeoForge mods and use a small helper library to register content and respond to game events.

> **Work in progress:** LuaForNeoForge is in early development and is not ready for use yet. Features may be incomplete or unstable, and APIs and implementation details can change without notice. The current target is Minecraft 1.21.1.

## What it does

- Loads Lua scripts from a mod JAR and gives each mod its own environment.
- Registers items, blocks, optional block items, and creative tabs through `LuaLibCore`.
- Connects Lua callbacks to item interactions, block placement and removal, and mod lifecycle events.
- Provides helpers for logging and sending player or server messages.
- Bundles a LuaJIT runtime with the language provider.

## Item registration: Java and Lua

Both examples register `example:ruby` with default item properties. They illustrate registration only; a model, texture, and translation are needed to give the item its intended appearance and name.

**Java with NeoForge 1.21.1** — a mod class creates a deferred register, adds the item, and attaches the register to the mod event bus. This follows the [NeoForge item documentation](https://docs.neoforged.net/docs/1.21.1/items/).

```java
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("example")
public class ExampleMod {
    private static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("example");

    static {
        ITEMS.registerSimpleItem("ruby");
    }

    public ExampleMod(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
```

**Lua with LuaForNeoForge** — in `Lua/mod.lua`, use the helper to register the item. The mod ID `example` comes from the mod's metadata.

```lua
local LuaLib = require("LuaLibCore")

LuaLib.newItem {
    name = "ruby"
}
```

LuaForNeoForge creates its own item class to support optional interaction callbacks, so the two items do not have identical interaction behavior. The included [example mod](luatest) shows the metadata and asset layout for a Lua mod.

## Documentation

For development and experimentation, build with JDK 21 using `./gradlew build` (or `gradlew.bat build` on Windows). The provider JAR is written to `build/libs`; a compatible NeoForge installation also needs Kotlin for Forge.

- [Usage guide](docs/usage.md) — setup, packaging a Lua mod, and the included example.
- [LuaLibCore guide](docs/lualibcore.md) — content registration, callbacks, messaging, and lifecycle hooks.

## License

LuaForNeoForge is licensed under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE) for additional notices.
