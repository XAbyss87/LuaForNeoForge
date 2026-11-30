package abyss.LuaLanguageLoader

import abyss.LuaCore
import abyss.eventHandlers.GlobalEvents
import abyss.luaObjects.LuaAPI.LuaAPI
import net.neoforged.bus.api.IEventBus
import party.iroiro.luajava.luajit.LuaJit

// Handles the Lua interpreter and helper scripts
internal object LuaModsLoader {

    var lua: LuaJit

    init {
        try { lua = LuaJit() }
        catch (e: Exception){
            throw Exception("Failed to initialize Lua interpreter / $e")
        }

        lua.openLibraries()
        lua.set("Events", GlobalEvents)
        loadLuaHelpers()

    }

    private fun readLuaResource(path: String): String = LuaCore::class.java
        .getResourceAsStream(path)
        ?.bufferedReader()
        ?.use { it.readText() }
        ?: error("Failed to load Lua resource: $path")

    internal fun loadLuaHelpers() {
        val environmentHelper = readLuaResource("/abyss/LuaFmlHelpers/EnvironmentManager.lua")
        val luaLibCore = readLuaResource("/abyss/LuaLib/LuaLibCore.lua")

        lua.set("LuaLibCoreSource", luaLibCore)
        lua.run(environmentHelper)
    }

    internal fun injectLuaMod(modID: String, modBus: IEventBus, source: String, apiInstace: LuaAPI) {
        // Register a Lua mod source with its own environment
        System.out.println("[luafml] injecting $modID.")

        lua.get("LoadMod").call(modID, modBus, source, apiInstace)

        System.out.println("[luafml] mod $modID injected successfully.")
    }
}