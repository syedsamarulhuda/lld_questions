package design_patterns.observer.event_bus

object CheckoutModule {
    private val purchaseObserver = EventObserver<PurchaseEvent> { event ->
        println("CheckoutModule: order ${event.orderId} — ₹${event.amount}")
    }

    fun init() {
        EventBus.subscribe(PurchaseEvent::class, purchaseObserver)
    }

    fun destroy() {
        EventBus.unsubscribe(PurchaseEvent::class, purchaseObserver)
    }
}