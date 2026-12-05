package abyss.content

import abyss.events.EventRegistry
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.Level

// Wrapper for custom Item class
class LuaItem internal constructor(properties: Properties) : Item(properties) {

    @JvmField
    val events = EventRegistry()

    override fun use(
        level: Level,
        player: Player,
        hand: InteractionHand
    ): InteractionResultHolder<ItemStack> {

        val stack = player.getItemInHand(hand)

        events.callEvent("onUse", level.isClientSide, level, player, hand)

        return InteractionResultHolder.sidedSuccess(
            stack,
            true
        )
    }

    override fun useOn(context: UseOnContext): InteractionResult {
        events.callEvent("onUseOnBlock", context.level.isClientSide, context)
        return super.useOn(context)
    }

    override fun hurtEnemy(stack: ItemStack, target: LivingEntity, attacker: LivingEntity): Boolean {
        events.callEvent("onHitEntity", attacker.level().isClientSide, stack, target, attacker)
        return super.hurtEnemy(stack, target, attacker)
    }

    override fun interactLivingEntity(
        stack: ItemStack,
        player: Player,
        interactionTarget: LivingEntity,
        hand: InteractionHand
    ): InteractionResult {

        val stack = player.getItemInHand(hand)

        events.callEvent("onInteractLivingEntity", player.level().isClientSide(), stack, player, interactionTarget, hand)

        return InteractionResult.SUCCESS
    }
}
