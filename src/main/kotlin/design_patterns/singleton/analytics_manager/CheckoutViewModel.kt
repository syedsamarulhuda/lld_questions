package design_patterns.singleton.analytics_manager

class CheckoutViewModel(
    private val analytics: AnalyticsManager = AnalyticsManager.getInstance()
) {
    fun onPurchaseComplete(orderId: String) {
        analytics.trackEvent(
            name = "purchase_complete",
            properties = mapOf("order_id" to orderId)
        )
    }
}