package abyss.loader

import abyss.LuaCore
import abyss.api.LuaAPI
import abyss.events.GlobalEvents
import net.neoforged.bus.api.IEventBus
import party.iroiro.luajava.luajit.LuaJit
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.extension
import kotlin.io.path.isRegularFile
import kotlin.io.path.nameWithoutExtension
import kotlin.io.path.readText

// Handles the Lua interpreter and helper scripts
internal object LuaModsLoader {

    private val lua: LuaJit

    init {
        try { lua = LuaJit() }
        catch (e: Exception){
            throw Exception("Failed to initialize Lua interpreter / $e")
        }

        lua.openLibraries()
        configureLuaJit()
        lua.set("Events", GlobalEvents)
        loadLuaHelpers()

    }

    private fun configureLuaJit() {
        val initScript = """
        if jit then
            jit.on()
            jit.opt.start(
                3,
                "+fma",
                "hotloop=20",
                "hotexit=5",
                "maxtrace=4000",
                "maxrecord=8000",
                "maxsnap=1000",
                "maxside=200",
                "maxmcode=8192",
                "sizemcode=64"
            )
        end

        -- Automatic garbage collection
        collectgarbage("setpause", 110)
        collectgarbage("setstepmul", 400)

        -- Option B: Uncomment below & remove Option A if driving GC manually via ServerTickEvent/ClientTickEvent
        -- collectgarbage("stop")
    """.trimIndent()

        lua.run(initScript)
    }

    private fun readLuaResource(path: String): String = LuaCore::class.java
        .getResourceAsStream(path)
        ?.bufferedReader()
        ?.use { it.readText() }
        ?: error("Failed to load Lua resource: $path")

    internal fun loadLuaHelpers() {
        val environmentHelper = readLuaResource("/abyss/LuaFmlHelpers/EnvironmentManager.lua")
        val root = Path.of(
            LuaCore::class.java.getResource("/abyss/LuaLib/LuaLibCore.lua")!!.toURI()
        ).parent

        Files.walk(root).use { paths ->
            paths.filter { it.isRegularFile() && it.extension == "lua" }
                .forEach {
                    lua.set("${it.nameWithoutExtension}Source", it.readText())
                }
        }

        lua.run(environmentHelper)
    }

    internal fun injectLuaMod(modID: String, modBus: IEventBus, source: String, apiInstace: LuaAPI) {
        // Register a Lua mod source with its own environment
        System.out.println("[luafml] injecting $modID.")

        lua.get("LoadMod").call(modID, modBus, source, apiInstace)

        System.out.println("[luafml] mod $modID injected successfully.")
    }
}
