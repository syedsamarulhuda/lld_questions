package design_patterns.facade.analytics_facade

import kotlinx.coroutines.*

class AnalyticsFacade(providers: List<AnalyticsProvider>) {
    private val analyticsProviders = providers.toList()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun trackEvent(name: String, properties: Map<String, String>) {
        analyticsProviders.forEach { provider ->
            scope.launch {
                runCatching {
                    provider.trackEvent(
                        name,
                        properties
                    )
                }.onFailure {
                    println("${provider} failed")
                }
            }
        }
    }

    fun cancelAnalyticsJob() {
        scope.cancel()
    }
}