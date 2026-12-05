package abyss.api

import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundSource
import net.minecraft.world.level.Level
import net.neoforged.neoforge.registries.DeferredHolder

class SoundInterface {
    fun playSound(
        sound: DeferredHolder<SoundEvent, SoundEvent>,
        level: Level,
        x: Double,
        y: Double,
        z: Double,
        volume: Float,
        pitch: Float,
    ) {
        require(!level.isClientSide) { "Sound playback requires a server-side level" }
        require(sound.isBound) { "Sound '${sound.id}' has not been registered yet" }

        level.playSound(null, x, y, z, sound, SoundSource.BLOCKS, volume, pitch)
    }
}
