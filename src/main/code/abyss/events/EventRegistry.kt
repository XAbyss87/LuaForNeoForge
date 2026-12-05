package abyss.events

import abyss.LuaCore
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModList
import net.neoforged.fml.event.lifecycle.ParallelDispatchEvent
import party.iroiro.luajava.value.LuaValue

// Framework for custom events system
open class EventRegistry internal constructor() {

    private val listeners = mutableMapOf<String, MutableList<LuaEvent>>()

    private fun getNeoForgeEventBus(): IEventBus {
        return ModList.get()
            .getModContainerById("neoforge")
            .orElseThrow()
            .eventBus ?: error("NeoForge event bus unavailable")
    }

    internal fun callEvent(eventName: String, isClientSide: Boolean, vararg args: Any) {

        LuaCore.luaDebug("[luafml] ___Event '$eventName' Called___")

        listeners[eventName]?.forEach {
            LuaCore.luaDebug("[luafml] ___Event '$eventName' Called For '$it'___")

            it.call(isClientSide, *args)
        }
    }

    fun RegisterEvent(eventName: String, isClientSide: Boolean, luaFunc: LuaValue) {
        registerListener(eventName, LuaEvent(luaFunc, isClientSide))
    }

    internal fun registerListener(eventName: String, listener: LuaEvent) {
        LuaCore.luaDebug("[luafml] ___Registered Event Listener For '$eventName' By '$listener'___")
        listeners.getOrPut(eventName) { mutableListOf() }.add(listener)
    }

    // A wrapper for bridgeNeoForge method for ParallelDispatchEvents specifically
    protected fun <T : ParallelDispatchEvent> HookLifeTimeEvent(
        eventType: Class<T>,
        bus: IEventBus? = null,
        action: () -> Unit,
    ) {
        bridgeNeoForge(
            bus = bus,
            eventType = eventType,
            execution = { event, _ -> event.enqueueWork { action() } },
            arguments = { emptyArray() }
        )
    }

    // Connects a Lua event to a NeoForge event.
    protected fun <T : net.neoforged.bus.api.Event> bridgeNeoForge(
        bus: IEventBus? = null,
        eventType: Class<T>,
        eventName: String? = null,
        condition: Boolean = true,
        execution: (T, () -> Unit) -> Unit = { _, task -> task() },
        arguments: (T) -> Array<out Any> = { arrayOf<Any>(it) }
    ) {

        val targetBus = bus ?: getNeoForgeEventBus()

        if (condition) {
            targetBus.addListener(eventType) { event ->
                execution(event) {
                    callEvent(eventName ?: "", false, *arguments(event))
                }
            }
        }
    }

    internal fun clearEvents() {
        listeners.clear()
    }
}
