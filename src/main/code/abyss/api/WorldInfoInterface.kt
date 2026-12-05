package abyss.api

import net.minecraft.server.MinecraftServer
import net.neoforged.neoforge.server.ServerLifecycleHooks

class WorldInfoInterface internal constructor() {

    fun getServer(): MinecraftServer? {
        return ServerLifecycleHooks.getCurrentServer()
    }

    fun getWorldTime(): Long {
        return getServer()?.overworld()?.gameTime ?: 0L
    }

    fun getWorldName(): String {
        return getServer()?.overworld()?.dimension()!!.location().toString()
    }

    fun getWorldDifficulty(): String {
        return getServer()?.overworld()?.difficulty.toString()
    }

    fun getWorldSeed(): Long {
        return getServer()?.overworld()?.seed ?: 0L
    }
}