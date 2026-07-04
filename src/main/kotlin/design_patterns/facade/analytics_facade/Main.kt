package design_patterns.facade.analytics_facade

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val firebaseProvider = FirebaseAnalytics()
        val mixpanelProvider = MixpanelAnalytics()
        val internalAnalyticsSDK = InternalAnalyticsSDK()
        val analyticsFacade = lazy {
            AnalyticsFacade(
                listOf(
                    firebaseProvider,
                    mixpanelProvider,
                    internalAnalyticsSDK
                )
            )
        }
        val viewModel = AnalyticsViewModel(analyticsFacade.value)
        viewModel.trackEvent("checkout", mapOf("amount" to "999"))
        delay(1000)
        viewModel.clear()
    }
}