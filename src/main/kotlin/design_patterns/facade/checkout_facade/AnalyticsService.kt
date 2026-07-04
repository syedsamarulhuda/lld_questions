package design_patterns.facade.checkout_facade

class AnalyticsService {
    suspend fun trackPurchase(orderId: String, amount: Double) {
        println("analytics sent for $orderId of amount $amount")
    }
}