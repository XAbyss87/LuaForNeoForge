package abyss.eventHandlers.eventClasses

interface Event {

    val callback: Any

    fun call(vararg args: Any) {}
}