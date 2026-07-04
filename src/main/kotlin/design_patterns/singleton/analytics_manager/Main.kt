package design_patterns.singleton.analytics_manager

fun main() {

    val analyticsManager = AnalyticsManager.initialize()
    val viewModel = CheckoutViewModel(analyticsManager)
    viewModel.onPurchaseComplete("101010")
}