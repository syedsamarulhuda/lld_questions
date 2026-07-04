package design_patterns.facade.analytics_facade

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class AnalyticsViewModel(
    private val analyticsFacade: AnalyticsFacade
) {
    fun trackEvent(name: String, properties: Map<String, String>) {
        analyticsFacade.trackEvent(name, properties)
    }

    fun clear() {
        analyticsFacade.cancelAnalyticsJob()
    }
}