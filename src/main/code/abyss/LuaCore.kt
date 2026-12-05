package abyss

import abyss.events.GlobalEvents
import abyss.registry.RegistrationHandler
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger
import java.util.concurrent.CopyOnWriteArrayList

// Acts as a shared endpoint for mods to communicate with
// Handles mod startup after mod creation
internal object LuaCore {
    private const val ID = "luaforneoforge"
    private const val DEBUG = true

    val LOGGER: Logger = LogManager.getLogger(ID)
    // Simple but helpful
    fun luaDebug(text: String){
        if (DEBUG) println("[luafml - DEBUG] $text")
    }

    private val registries = CopyOnWriteArrayList<RegistrationHandler>()

    fun addRegistrationHandler(handler: RegistrationHandler) {
        registries.add(handler)
    }

    fun initialize() {
        luaDebug("LuaCore initialized")
        luaDebug("All Lua mods loaded")
        GlobalEvents.onRegister()

        registries.forEach { it.registerAll() }
    }
}
