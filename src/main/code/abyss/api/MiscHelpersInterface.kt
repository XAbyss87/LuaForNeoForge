package abyss.api

import net.minecraft.core.BlockPos
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.AABB
import net.minecraft.world.phys.Vec3
import party.iroiro.luajava.JFunction
import java.util.*

/** Common lookups for values passed to Lua callbacks. */
class MiscHelpersInterface internal constructor() {
    @JvmField
    val javaListToTable = JFunction { lua ->
        val list = lua.toJavaObject(1)
        if (list is List<*>) {
            lua.push(list)
            1
        } else {
            lua.push("javaListToTable expects a Java List")
            -1
        }
    }

    fun getPlayerFromEntity(value: Any?): Player? = value as? Player

    fun getEntityName(value: Any?): String {
        return (value as Entity).displayName?.string ?: "NO DISPLAY NAME"
    }

    fun getEntityPosition(value: Any?): Vec3? = (value as? Entity)?.position()

    fun getEntityLevel(value: Any?): Level? = (value as? Entity)?.level()

    fun toBlockPos(x: Double, y: Double, z: Double): BlockPos? {
        return BlockPos.containing(x, y, z)
    }

    private fun fitsBlockCoordinate(value: Double): Boolean =
        value >= Int.MIN_VALUE.toDouble() && value < Int.MAX_VALUE.toDouble() + 1.0

    fun getItemStackByName(name: String): ItemStack? {
        val id = ResourceLocation.tryParse(name.trim().lowercase(Locale.ROOT)) ?: return null
        val item = BuiltInRegistries.ITEM.getOptional(id).orElse(null) ?: return null
        return ItemStack(item)
    }

    fun getEntityTypeId(value: Any?): String? {
        val entity = value as? Entity ?: return null
        return BuiltInRegistries.ENTITY_TYPE.getKey(entity.type).toString()
    }

    fun getItemIdFromStack(value: Any?): String? {
        val stack = value as? ItemStack ?: return null
        if (stack.isEmpty) return null
        return BuiltInRegistries.ITEM.getKey(stack.item).toString()
    }

    fun getBlockIdFromState(value: Any?): String? {
        val state = value as? BlockState ?: return null
        return BuiltInRegistries.BLOCK.getKey(state.block).toString()
    }

    fun getEntitiesInRadius(pos: BlockPos, level: Level, radius: Double): List<Entity?> {
        val searchBox = AABB(pos).inflate(radius)

        val centerVec = Vec3.atCenterOf(pos)
        val radiusSqr = radius * radius

        return level.getEntitiesOfClass(Entity::class.java, searchBox) { entity ->
            entity.isAlive && entity.distanceToSqr(centerVec) <= radiusSqr
        }
    }

    fun getEntitiesInRadius(source: Entity, radius: Double): List<LivingEntity> {
        val level = source.level()
        val center = source.position()

        // AABB.ofSize takes the full diameter (radius * 2) for X, Y, and Z
        val searchBox = AABB.ofSize(center, radius * 2.0, radius * 2.0, radius * 2.0)
        val radiusSqr = radius * radius

        return level.getEntitiesOfClass(LivingEntity::class.java, searchBox) { target ->
            target != source && target.isAlive && target.distanceToSqr(center) <= radiusSqr
        }
    }
}
