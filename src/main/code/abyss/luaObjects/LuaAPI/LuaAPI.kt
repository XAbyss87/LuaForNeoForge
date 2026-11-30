package abyss.luaObjects.LuaAPI

import abyss.LuaCore
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player
import net.neoforged.bus.api.IEventBus

// Acts as a middle-man for connecting Lua mods to the NeoForge API
class LuaAPI(modID: String, modBus: IEventBus) {

    @JvmField
    val registryInterface = RegistryInterface(modID, modBus)

    @JvmField
    val MessageInterface = MessageInteraface()

    @JvmField
    val WorldInfoInterface = WorldInfoInterface()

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

    // Override the serverMessage function since it needs the MinecraftServer object from WorldInfoInterface
    fun serverMessage(text: String){
        MessageInterface.serverMessage(text, WorldInfoInterface.getServer())
    }
}