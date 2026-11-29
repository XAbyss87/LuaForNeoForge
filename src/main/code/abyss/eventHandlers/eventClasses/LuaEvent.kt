package abyss.eventHandlers.eventClasses

import party.iroiro.luajava.value.LuaValue

class LuaEvent(override val callback: LuaValue) : Event {
    override fun call(vararg args: Any) {
        callback.call(*args)
    }
}