# Maintaining the Lua API documentation

`LuaLibCore` combines `LuaLibEvents`, `LuaLibMessages`, `LuaLibRegistries`, and `LuaLibMiscHelpers`. Scripts can also require these modules individually and load `Vector3` separately.

- Update this reference in the same change as any public export, options field, default, callback, or return type. Update the quickstart or reference examples that use it.
- Check exported names against the Lua modules, input validation and defaults against the Kotlin API and registries, and callback order and results against the content hooks.
- Syntax-check examples with LuaJIT. In the bundled test mod, exercise the affected path and record which examples were run in the change summary.

Implementation · [combined exports](../src/main/resources/abyss/LuaLib/LuaLibCore.lua), [available modules](../src/main/resources/abyss/LuaFmlHelpers/EnvironmentManager.lua).
