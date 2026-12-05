package abyss.client.particle

import abyss.LuaCore
import abyss.content.LuaParticleType
import net.minecraft.core.particles.ParticleType
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent
import net.neoforged.neoforge.registries.DeferredHolder

/** Binds registered Lua particle types to their renderer on the physical client. */
internal object ParticleProviders {
    /** Hooks the owning mod's bus and resolves its handles when NeoForge requests sprite providers. */
    fun register(
        modBus: IEventBus,
        particles: Collection<DeferredHolder<ParticleType<*>, out ParticleType<*>>>,
    ) {
        modBus.addListener(RegisterParticleProvidersEvent::class.java) { event ->
            for (particle in particles) {
                val particleType = particle.get()
                check(particleType is LuaParticleType) { "Particle '${particle.id}' must be a Lua particle type" }

                event.registerSpriteSet(particleType) { sprites ->
                    LuaParticle.Provider(sprites, particleType.scale)
                }
                LuaCore.LOGGER.debug("Bound client sprite provider for particle '{}' with scale {}", particle.id, particleType.scale)
            }
        }
    }
}
