package design_patterns.observer.event_bus

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArraySet
import kotlin.reflect.KClass

object EventBus {

    // Key = event type (KClass)
    // Value = set of subscribers for that type
    private val subscribers = ConcurrentHashMap<KClass<*>, CopyOnWriteArraySet<EventObserver<*>>>()

    // Subscribe to a specific event type
    fun <T : Any> subscribe(
        type: KClass<T>,
        observer: EventObserver<T>
    ) {
        subscribers
            .getOrPut(type) { CopyOnWriteArraySet() }
            .add(observer)
    }

    // Unsubscribe
    fun <T : Any> unsubscribe(
        type: KClass<T>,
        observer: EventObserver<T>
    ) {
        subscribers[type]?.remove(observer)
    }

    // Publish — routes to correct subscribers by type
    @Suppress("UNCHECKED_CAST")
    fun <T : Any> publish(event: T) {
        val type = event::class
        subscribers[type]?.forEach { observer ->
            (observer as EventObserver<T>).onEvent(event)
        }
    }
}