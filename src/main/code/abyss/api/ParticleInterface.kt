package abyss.api

import abyss.LuaCore
import net.minecraft.core.particles.ParticleType
import net.minecraft.core.particles.SimpleParticleType
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.Level
import net.neoforged.neoforge.registries.DeferredHolder

/** Spawns registered Lua particles from gameplay callbacks. */
class ParticleInterface {
    /**
     * Resolves the handle returned by registration and broadcasts from a server level by default.
     * Set [clientSide] to spawn locally with a client level. A level on the other side is skipped.
     * A [count] of zero spawns one particle with each velocity component set to its offset times [speed].
     */
    fun spawnParticle(
        particle: DeferredHolder<ParticleType<*>, SimpleParticleType>,
        level: Level,
        x: Double,
        y: Double,
        z: Double,
        count: Int,
        xOffset: Double,
        yOffset: Double,
        zOffset: Double,
        speed: Double,
        clientSide: Boolean,
    ) {
        require(particle.isBound) { "Particle '${particle.id}' has not been registered yet" }
        if (level.isClientSide != clientSide) {
            LuaCore.LOGGER.debug(
                "Skipped particle '{}': clientSide={} but level.isClientSide={}",
                particle.id, clientSide, level.isClientSide,
            )
            return
        }

        val particleType = particle.get()
        if (level is ServerLevel) {
            val recipients = level.sendParticles(particleType, x, y, z, count, xOffset, yOffset, zOffset, speed)
            LuaCore.LOGGER.debug(
                "Sent particle '{}' from server at ({}, {}, {}): count={}, recipients={}",
                particle.id, x, y, z, count, recipients,
            )
            return
        }

        if (!clientSide) return

        LuaCore.LOGGER.debug("Spawning particle '{}' locally at ({}, {}, {}): count={}", particle.id, x, y, z, count)

        // Zero count uses the offsets as a velocity vector for one particle.
        if (count == 0) {
            level.addParticle(particleType, x, y, z, xOffset * speed, yOffset * speed, zOffset * speed)
            return
        }

        val random = level.random
        repeat(count) {
            level.addParticle(
                particleType,
                x + random.nextGaussian() * xOffset,
                y + random.nextGaussian() * yOffset,
                z + random.nextGaussian() * zOffset,
                random.nextGaussian() * speed,
                random.nextGaussian() * speed,
                random.nextGaussian() * speed,
            )
        }
    }
}
