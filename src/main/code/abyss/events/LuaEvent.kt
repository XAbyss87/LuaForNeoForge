package abyss.events

import party.iroiro.luajava.value.LuaValue

internal class LuaEvent(private val callback: LuaValue, private val isClientSide: Boolean) {
    fun call(callerIsClientSide: Boolean, vararg args: Any) {
        if (callerIsClientSide == isClientSide)
            callback.call(*args)
    }
}
