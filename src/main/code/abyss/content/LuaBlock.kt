package abyss.content

import abyss.events.EventRegistry
import net.minecraft.core.BlockPos
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

// Wrapper for custom Block class
class LuaBlock internal constructor(properties: Properties) : Block(properties) {

    @JvmField
    val events = EventRegistry()

    protected override fun onPlace(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        oldState: BlockState,
        movedByPiston: Boolean ) {
        events.callEvent("onPlace", level.isClientSide, state, level, pos, oldState, movedByPiston)
    }

    protected override fun onRemove(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        oldState: BlockState,
        movedByPiston: Boolean
    ) {
        events.callEvent("onBroken", level.isClientSide, state, level, pos, oldState, movedByPiston)
    }

    protected override fun useWithoutItem(
        state: BlockState,
        level: Level,
        pos: BlockPos,
        player: Player,
        hit: BlockHitResult,
    ): InteractionResult {
        events.callEvent("onUseWithoutItem", level.isClientSide, state, level, pos, player, hit)
        return super.useWithoutItem(state, level, pos, player, hit)
    }

    override fun playerWillDestroy(level: Level, pos: BlockPos, state: BlockState, player: Player): BlockState {
        events.callEvent("onPlayerWillDestroy", level.isClientSide, level, pos, state, player)
        return super.playerWillDestroy(level, pos, state, player)
    }

    fun detonate(level: Level, pos: BlockPos, explosionRadius: Float = 4.0f) {
        if (!level.isClientSide) {
            level.removeBlock(pos, false)
            level.explode(
                null,
                pos.x + 0.5,
                pos.y + 0.5,
                pos.z + 0.5,
                explosionRadius,
                Level.ExplosionInteraction.BLOCK
            )
        }
    }
}
