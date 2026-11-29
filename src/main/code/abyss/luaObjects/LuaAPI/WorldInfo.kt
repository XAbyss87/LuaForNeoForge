package abyss.luaObjects.LuaAPI

import net.minecraft.server.MinecraftServer
import net.neoforged.neoforge.server.ServerLifecycleHooks

class WorldInfo {
    private var server = ServerLifecycleHooks.getCurrentServer()

    fun getServer(): MinecraftServer? {
        return server
    }

    fun getWorldTime(): Long {
        return server?.overworld()?.gameTime ?: 0L
    }

    fun getWorldName(): String {
        return server?.overworld()?.dimension()!!.location().toString()
    }

    fun getWorldDifficulty(): String {
        return server?.overworld()?.difficulty.toString()
    }

    fun getWorldSeed(): Long {
        return server?.overworld()?.seed ?: 0L
    }
}