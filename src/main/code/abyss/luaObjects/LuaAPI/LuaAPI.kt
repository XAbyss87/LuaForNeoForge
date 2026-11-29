package abyss.luaObjects.LuaAPI

import abyss.LuaCore
import abyss.registers.RegistrationHandler
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player
import net.neoforged.bus.api.IEventBus

// Acts as a middle-man for connecting Lua mods to the NeoForge API
class LuaAPI(modID: String, modBus: IEventBus) {

    val registryInterface = RegistrationHandler(modID, modBus)

    val WorldInfo = WorldInfo()

    fun log(text: String){
        LuaCore.LOGGER.info(text)
    }
    fun warning(text: String){
        LuaCore.LOGGER.warn(text)
    }

    fun ClientMessage(text: String, player: Player){
        player.displayClientMessage(
            Component.literal(text),
            false
        )
    }
}