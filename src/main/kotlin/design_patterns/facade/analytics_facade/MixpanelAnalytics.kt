package design_patterns.facade.analytics_facade

class MixpanelAnalytics : AnalyticsProvider {

    private fun mixpanelTrack(eventName: String, properties: Map<String, Any>) {
        println("MixPanel: Event Logged event: $eventName properties: $properties")
    }

    override suspend fun trackEvent(name: String, properties: Map<String, Any>) {
        mixpanelTrack(name, properties)
    }
}