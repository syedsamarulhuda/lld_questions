package design_patterns.observer.event_bus

data class PurchaseEvent(val orderId: String, val amount: Double)