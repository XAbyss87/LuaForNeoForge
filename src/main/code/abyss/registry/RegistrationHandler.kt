package abyss.registry

import abyss.LuaCore
import abyss.client.particle.ParticleProviders
import abyss.content.LuaBlock
import abyss.content.LuaItem
import abyss.content.LuaParticleType
import net.minecraft.core.component.DataComponents
import net.minecraft.core.particles.ParticleType
import net.minecraft.core.particles.SimpleParticleType
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.*
import net.minecraft.world.item.component.CustomModelData
import net.minecraft.world.item.component.Unbreakable
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.loading.FMLEnvironment
import net.neoforged.neoforge.registries.DeferredBlock
import net.neoforged.neoforge.registries.DeferredHolder
import net.neoforged.neoforge.registries.DeferredItem
import net.neoforged.neoforge.registries.DeferredRegister

// Wrapper around DeferredRegisters
// Connects to LuaCore allowing mods to register items on the same event call 'onStart'
class RegistrationHandler internal constructor(val modID: String, private val modBus: IEventBus) {

    init {
        LuaCore.addRegistrationHandler(this)
    }

    private val items: DeferredRegister.Items = DeferredRegister.createItems(modID)
    private val blocks: DeferredRegister.Blocks = DeferredRegister.createBlocks(modID)
    private val creativeTab: DeferredRegister<CreativeModeTab> = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, modID)
    private val sounds: DeferredRegister<SoundEvent> = DeferredRegister.create(Registries.SOUND_EVENT, modID)
    private val particles: DeferredRegister<ParticleType<*>> = DeferredRegister.create(Registries.PARTICLE_TYPE, modID)

    private val registeredItems = mutableMapOf<String, DeferredItem<LuaItem>>()
    private val registeredBlocks = mutableMapOf<String, DeferredBlock<LuaBlock>>()
    private val registeredCreativeTabs = mutableMapOf<String, DeferredHolder<CreativeModeTab, CreativeModeTab>>()
    private val registeredSounds = mutableMapOf<String, DeferredHolder<SoundEvent, SoundEvent>>()
    private val registeredConsumables = mutableMapOf<String, DeferredItem<Item>>()
    internal fun registerAll(){
         items.register(modBus)
         blocks.register(modBus)
         creativeTab.register(modBus)
         sounds.register(modBus)
         particles.register(modBus)

         // Particle types are registered on both sides, but sprite providers exist only on the physical client.
         if (FMLEnvironment.dist == Dist.CLIENT && particles.entries.isNotEmpty()) {
             ParticleProviders.register(modBus, particles.entries)
         }
    }

    fun registerItem(itemOptions: Map<String, Any>): DeferredItem<LuaItem>? {

        val name = itemOptions["name"].toString()


        registeredItems[name] = items.registerItem(
            name,
            ::LuaItem,
            Item.Properties().apply {
                itemOptions["stackSize"]?.let { stackSize ->
                    this.stacksTo((stackSize as Number).toInt())
                }

                itemOptions["durability"]?.let { durability ->
                    this.durability((durability as Number).toInt())
                }

                if (itemOptions["fireResistant"] == true) {
                    this.fireResistant()
                }

                itemOptions["rarity"]?.let {
                    this.rarity(it as? Rarity ?: Rarity.valueOf((it as String).uppercase()))
                }

                if (itemOptions["noRepair"] == true) {
                    this.setNoRepair()
                }

                itemOptions["craftRemainder"]?.let { craftRemainder ->
                    val stack = craftRemainder as ItemStack
                    require(!stack.isEmpty) { "Item '$name' craftRemainder must be a non-empty ItemStack" }
                    this.craftRemainder(stack.item)
                }

                if (itemOptions["unbreakable"] == true) {
                    this.component(DataComponents.UNBREAKABLE, Unbreakable(true))
                }

                itemOptions["enchantmentGlintOverride"]?.let { enchantmentGlintOverride ->
                    this.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, enchantmentGlintOverride as Boolean)
                }

                itemOptions["customModelData"]?.let { customModelData ->
                    this.component(DataComponents.CUSTOM_MODEL_DATA, CustomModelData((customModelData as Number).toInt()))
                }
            }
        )

        return registeredItems[name]
    }

    fun registerBlock(blockOptions: Map<String, Any>): DeferredBlock<LuaBlock>? {

        val name = blockOptions["name"] as String
        val blockitem = blockOptions["blockItem"] as Boolean? ?: false

        val block = blocks.registerBlock(
            name,
            ::LuaBlock,
            BlockBehaviour.Properties.of().apply {
                blockOptions["strength"]?.let { strength ->
                    this.strength((strength as Number).toFloat())
                }

                blockOptions["destroyTime"]?.let { destroyTime ->
                    this.destroyTime((destroyTime as Number).toFloat())
                }

                blockOptions["explosionResistance"]?.let { explosionResistance ->
                    this.explosionResistance((explosionResistance as Number).toFloat())
                }

                blockOptions["lightLevel"]?.let { lightLevel ->
                    val level = (lightLevel as Number).toInt()
                    require(level in 0..15 && lightLevel.toDouble() == level.toDouble()) {
                        "Block '$name' lightLevel must be an integer from 0 to 15"
                    }
                    this.lightLevel { level }
                }

                blockOptions["friction"]?.let { friction ->
                    this.friction((friction as Number).toFloat())
                }

                blockOptions["speedFactor"]?.let { speedFactor ->
                    this.speedFactor((speedFactor as Number).toFloat())
                }

                blockOptions["jumpFactor"]?.let { jumpFactor ->
                    this.jumpFactor((jumpFactor as Number).toFloat())
                }

                if (blockOptions["requiresCorrectToolForDrops"] == true) {
                    this.requiresCorrectToolForDrops()
                }

                if (blockOptions["noCollision"] == true) {
                    this.noCollission()
                }

                if (blockOptions["noOcclusion"] == true) {
                    this.noOcclusion()
                }

                if (blockOptions["noLootTable"] == true) {
                    this.noLootTable()
                }

                if (blockOptions["replaceable"] == true) {
                    this.replaceable()
                }
            }
        )

        registeredBlocks[name] = block

        if (blockitem)
            items.registerSimpleBlockItem(block)

        return registeredBlocks[name]
    }

    fun registerCreativeTab(name: String, title: String, icon: ItemStack? = null) {

        val icon = icon ?: ItemStack(Items.DIAMOND)

        registeredCreativeTabs[name] = creativeTab.register(name) { ->
            CreativeModeTab.builder()
                .title(Component.translatable(title))
                .icon { icon }
                .displayItems(registeredItems.values.toList() + registeredBlocks.values.toList())
                .withSearchBar()
                .build()
        }
    }

    fun registerVariableRangeSound(name: String): DeferredHolder<SoundEvent, SoundEvent>? {
        registeredSounds[name] = sounds.register(
            name
        ) { _ -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(modID, name)) }

        return registeredSounds[name]
    }

    fun registerFixedRangeSound(name: String, range: Float): DeferredHolder<SoundEvent, SoundEvent>? {
        registeredSounds[name] = sounds.register(
            name
        ) { -> SoundEvent.createFixedRangeEvent(ResourceLocation.fromNamespaceAndPath(modID, name), range) }

        return registeredSounds[name]
    }

    /** Queues a particle type during mod registration and returns its deferred handle to Lua. */
    fun registerSimpleParticle(name: String, limiter: Boolean = false, scale: Float = 1.0f): DeferredHolder<ParticleType<*>, SimpleParticleType> {
        require(scale.isFinite() && scale > 0.0f) { "Particle '$name' scale must be a positive finite number" }

        val particle = particles.register<SimpleParticleType>(name) { -> LuaParticleType(limiter, scale) }
        LuaCore.LOGGER.debug("Queued particle '{}' with scale {} and limiter override {}", particle.id, scale, limiter)
        return particle
    }

    fun registerConsumable(name: String, options: Map<String, Any>){
        val foodProperties: FoodProperties = FoodProperties.Builder()
            .build()

        registeredConsumables[name] =
            items.registerSimpleItem(name,
                { foodProperties } as Item.Properties)
    }
}
