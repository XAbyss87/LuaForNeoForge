package abyss.client.particle

import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.particle.*
import net.minecraft.core.particles.SimpleParticleType

/** Renders a Lua particle on the client using the sprites from its particle JSON. */
class LuaParticle(
    level: ClientLevel,
    x: Double,
    y: Double,
    z: Double,
    dx: Double = 1.0,
    dy: Double = 1.0,
    dz: Double = 1.0,
    lifetime: Int = 20,
    gravity: Float = 9.81f,
    scale: Float = 1.0f,
    private val spriteSet: SpriteSet
) : TextureSheetParticle(level, x, y, z, dx, dy, dz) {

    init {
        this.gravity = gravity
        this.lifetime = lifetime
        this.scale(scale)
        // Set the initial sprite before the first render.
        setSpriteFromAge(spriteSet)
    }

    override fun tick() {
        // Advance the animation based on the particle's age.
        setSpriteFromAge(spriteSet)
        // Handle built-in particle movement.
        super.tick()
    }

    override fun getRenderType(): ParticleRenderType = ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT

    /** Creates a rendered particle from the position and motion supplied by Minecraft. */
    class Provider(private val sprites: SpriteSet, private val scale: Float) : ParticleProvider<SimpleParticleType> {
        override fun createParticle(
            type: SimpleParticleType,
            level: ClientLevel,
            x: Double,
            y: Double,
            z: Double,
            xSpeed: Double,
            ySpeed: Double,
            zSpeed: Double
        ): Particle {
            return LuaParticle(
                level, x, y, z,
                dx = xSpeed,
                dy = ySpeed,
                dz = zSpeed,
                scale = scale,
                spriteSet = sprites,
            )
        }
    }
}
