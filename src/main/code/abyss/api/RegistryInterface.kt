package abyss.api

import abyss.content.LuaBlock
import abyss.content.LuaItem
import abyss.registry.RegistrationHandler
import net.minecraft.core.particles.ParticleType
import net.minecraft.core.particles.SimpleParticleType
import net.minecraft.sounds.SoundEvent
import net.minecraft.world.item.ItemStack
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredHolder
import net.neoforged.neoforge.registries.DeferredItem

// Wrapper for RegistrationHandler access
class RegistryInterface internal constructor(modID: String, modBus: IEventBus) {

    private val registrationHandler = RegistrationHandler(modID, modBus)

    fun item(options: Map<String, Any>): DeferredItem<LuaItem>? {
        return registrationHandler.registerItem(options)
    }

    fun block(options: Map<String, Any>): DeferredBlock<LuaBlock>? {
        return registrationHandler.registerBlock(options)
    }

    fun creativeTab(name: String, title: String, icon: ItemStack?){
        registrationHandler.registerCreativeTab(name, title, icon)
    }

    fun variableRangeSound(name: String): DeferredHolder<SoundEvent, SoundEvent>? {
        return registrationHandler.registerVariableRangeSound(name)
    }

    fun fixedRangeSound(name: String, range: Float): DeferredHolder<SoundEvent, SoundEvent>? {
        return registrationHandler.registerFixedRangeSound(name, range)
    }

    /** Returns the mod's deferred particle handle for [ParticleInterface.spawnParticle]. */
    fun simpleParticle(name: String, limiter: Boolean, scale: Float = 1.0f): DeferredHolder<ParticleType<*>, SimpleParticleType> {
        return registrationHandler.registerSimpleParticle(name, limiter, scale)
    }

    fun getItem(item: DeferredItem<LuaItem>): LuaItem {
        return item.get()
    }

    fun getBlock(block: DeferredBlock<LuaBlock>): LuaBlock {
        return block.get()
    }
}
