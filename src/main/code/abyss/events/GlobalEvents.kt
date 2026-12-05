package abyss.events

import abyss.LuaCore
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent
import net.neoforged.neoforge.common.NeoForge
import net.neoforged.neoforge.event.entity.player.PlayerEvent

// Shared events for all mods
// Custom event implementation for mods will eventually go here - maybe

internal object GlobalEvents : EventRegistry() {
    private const val REGISTER_EVENT = "onRegister"

    private fun onStart() {
        callEvent("onStart", false)
    }

    fun onRegister() {
        callEvent(REGISTER_EVENT, false)
    }

    init {
        bridgeNeoForge(NeoForge.EVENT_BUS, PlayerEvent.PlayerLoggedInEvent::class.java, "onPlayerJoin") { event ->
            arrayOf(event.entity)
        }

        bridgeNeoForge(NeoForge.EVENT_BUS, PlayerEvent.PlayerLoggedOutEvent::class.java, "onPlayerLeave") { event ->
            arrayOf(event.entity)
        }

        bridgeNeoForge(NeoForge.EVENT_BUS, PlayerEvent.PlayerRespawnEvent::class.java, "onPlayerRespawn") { event ->
            arrayOf(event.entity, event.isEndConquered)
        }

        bridgeNeoForge(
            NeoForge.EVENT_BUS,
            PlayerEvent.PlayerChangedDimensionEvent::class.java,
            "onPlayerChangedDimension"
        ) { event ->
            arrayOf(event.entity, event.from.location().toString(), event.to.location().toString())
        }

        HookLifeTimeEvent(FMLConstructModEvent::class.java) {
            LuaCore.initialize()
        }

        HookLifeTimeEvent(FMLCommonSetupEvent::class.java) {
            onStart()
        }
    }
}
