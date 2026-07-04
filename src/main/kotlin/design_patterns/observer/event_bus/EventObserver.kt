package design_patterns.observer.event_bus

fun interface EventObserver<T> {
    fun onEvent(event: T)
}