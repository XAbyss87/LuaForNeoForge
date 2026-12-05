package abyss.api

import abyss.LuaCore
import net.neoforged.bus.api.IEventBus

// Acts as a middle-man for connecting Lua mods to the NeoForge API
class LuaAPI internal constructor(modID: String, modBus: IEventBus) {

    @JvmField
    val registryInterface = RegistryInterface(modID, modBus)

    @JvmField
    val WorldInfoInterface = WorldInfoInterface()

    @JvmField
    val MessageInterface = MessageInteraface(WorldInfoInterface)

    @JvmField
    val miscHelpersInterface = MiscHelpersInterface()

    @JvmField
    val soundInterface = SoundInterface()

    @JvmField
    val particleInterface = ParticleInterface()

    fun log(text: String){
        LuaCore.LOGGER.info(text)
    }
    fun warning(text: String){
        LuaCore.LOGGER.warn(text)
    }
}
