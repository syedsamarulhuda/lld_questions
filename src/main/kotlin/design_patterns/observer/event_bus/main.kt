package design_patterns.observer.event_bus

fun main() {
    HomeModule.init()
    CheckoutModule.init()

    AuthModule.login("samar_101")
    AuthModule.logout("samar_101")
    EventBus.publish(PurchaseEvent("ORD_001", 1999.0))

    HomeModule.destroy()
    CheckoutModule.destroy()
}