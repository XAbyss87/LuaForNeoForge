package abyss.luaObjects.LuaAPI

import net.minecraft.network.chat.Component
import net.minecraft.server.MinecraftServer
import net.minecraft.world.entity.player.Player

open class MessageInteraface {
    fun clientMessage(text: String, player: Player){
        player.displayClientMessage(Component.literal(text), false)
    }

    open fun serverMessage(text: String, server: MinecraftServer?){
        server?.sendSystemMessage(Component.literal(text))
    }
}