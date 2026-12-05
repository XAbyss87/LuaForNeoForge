package abyss.api

import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player

class MessageInteraface internal constructor(val worldInfoInterface: WorldInfoInterface) {
    fun clientMessage(text: String, player: Player){
        player.displayClientMessage(Component.literal(text), false)
    }

    fun serverMessage(text: String){
        worldInfoInterface.getServer()?.sendSystemMessage(Component.literal(text))
    }
}