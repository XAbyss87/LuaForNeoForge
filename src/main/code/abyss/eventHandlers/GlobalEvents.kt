package abyss.eventHandlers

import abyss.LuaCore
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent
import net.neoforged.neoforge.common.NeoForge
import net.neoforged.neoforge.event.entity.player.PlayerEvent

// Shared events for all mods
// Custom event implementation for mods will eventually go here - maybe

object GlobalEvents : EventRegistry() {
    // Custom events
    fun onStart(){
        callEvent("onStart")
    }

    fun onRegister(){
        callEvent("onRegister")
    }

    init {
        bridgeNeoForge(
            NeoForge.EVENT_BUS,
            PlayerEvent.PlayerLoggedInEvent::class.java,
            "onPlayerJoin"
        ) { event -> arrayOf(event.entity) }

        // Call LuaCore.initialize() after FMLConstructModEvent

        HookLifeTimeEvent(FMLConstructModEvent::class.java) {
            LuaCore.initialize()
        }

        HookLifeTimeEvent(FMLCommonSetupEvent::class.java) {
            onStart()
        }
    }
}