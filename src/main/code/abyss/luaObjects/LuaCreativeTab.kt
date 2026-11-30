package abyss.luaObjects

import net.minecraft.core.registries.Registries
import net.neoforged.neoforge.registries.DeferredRegister

class LuaCreativeTab(modID: String) {
    val creativeTab = DeferredRegister.create(
        Registries.CREATIVE_MODE_TAB,
        modID)


}