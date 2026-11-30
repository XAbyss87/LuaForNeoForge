package abyss.eventHandlers

import abyss.LuaCore
import abyss.eventHandlers.eventClasses.Event
import abyss.eventHandlers.eventClasses.LuaEvent
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModList
import net.neoforged.fml.event.lifecycle.ParallelDispatchEvent
import party.iroiro.luajava.value.LuaValue

// Framework for custom events system
open class EventRegistry {

    private val listeners = mutableMapOf<String, MutableList<Event>>()

    fun callEvent(eventName: String, vararg args: Any) {

        LuaCore.luaDebug("[luafml] ___Event '$eventName' Called___")

        listeners[eventName]?.forEach {
            LuaCore.luaDebug("[luafml] ___Event '$eventName' Called For '$it'___")

            it.call(*args)
        }
    }

    fun RegisterEvent(eventName: String, luaFunc: LuaValue) {
        LuaCore.luaDebug("[luafml] ___Registered Event Listener For '$eventName' By '$luaFunc'___")

        listeners.getOrPut(eventName) { mutableListOf() }.add(LuaEvent(luaFunc))
    }

    // A wrapper for bridgeNeoForge method for ParallelDispatchEvents specifically
    inline fun <reified T : ParallelDispatchEvent> HookLifeTimeEvent(
        eventType: Class<T>,
        crossinline action: () -> Unit,
    ) {
        bridgeNeoForge(
            eventType = eventType,
            execution = { event, _ -> event.enqueueWork { action() } },
            arguments = { emptyArray() }
        )
    }

    // A wrapper for connecting to NeoForge events while allowing crossinline execution
    inline fun <reified T : net.neoforged.bus.api.Event> bridgeNeoForge(
        bus: IEventBus? = null,
        eventType: Class<T>,
        eventName: String? = null,
        condition: Boolean = true,
        crossinline execution: (T, () -> Unit) -> Unit = { _, task -> task() },
        crossinline arguments: (T) -> Array<out Any> = { arrayOf(it) }
    ) {

        val targetBus = bus ?: ModList.get()
            .getModContainerById("neoforge")
            .orElseThrow()
            .eventBus ?: error("NeoForge event bus unavailable")

        if (condition) {
            targetBus.addListener(eventType) { event ->
                execution(event) {
                    callEvent(eventName ?: "", *arguments(event)) }
            }
        }
    }

    fun clearEvents() {
        listeners.clear()
    }
}