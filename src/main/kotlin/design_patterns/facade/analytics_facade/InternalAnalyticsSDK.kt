package design_patterns.facade.analytics_facade

class InternalAnalyticsSDK : AnalyticsProvider {

    private suspend fun sendEvent(event: AnalyticsEvent) {
        println("InternalAnalyticsSDK: Event Logged event: ${event.name} properties: ${event.properties}")

    }

    override suspend fun trackEvent(name: String, properties: Map<String, Any>) {
        val analytics = AnalyticsEvent(name, properties.mapValues { it.value.toString() })
        sendEvent(analytics)
    }
}