package design_patterns.facade.analytics_facade

interface AnalyticsProvider {

   suspend fun trackEvent(
        name: String,
        properties: Map<String, Any>
    )
}