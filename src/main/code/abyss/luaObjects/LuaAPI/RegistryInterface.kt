package abyss.luaObjects.LuaAPI

import abyss.luaObjects.LuaBlock
import abyss.luaObjects.LuaItem
import abyss.registers.RegistrationHandler
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredItem

class RegistryInterface(modID: String, modBus: IEventBus) {

    @JvmField
    val registrationHandler = RegistrationHandler(modID, modBus)

    fun item(name: String): DeferredItem<LuaItem>? {
        return registrationHandler.registerItem(name)
    }

    fun block(name: String, blockItem: Boolean = false): DeferredBlock<LuaBlock>? {
        return registrationHandler.registerBlock(name, blockItem)
    }

    fun getItem(item: DeferredItem<LuaItem>): LuaItem {
        return item.get()
    }

    fun getBlock(block: DeferredBlock<LuaBlock>): LuaBlock {
        return block.get()
    }
}