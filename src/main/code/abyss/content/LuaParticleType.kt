package abyss.content

import net.minecraft.core.particles.SimpleParticleType

/** Stores the scale shared by all spawns of a registered Lua particle. */
internal class LuaParticleType(limiter: Boolean, val scale: Float) : SimpleParticleType(limiter)
