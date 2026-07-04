package design_patterns.facade.analytics_facade

class FirebaseAnalytics : AnalyticsProvider {

    private fun firebaseLogEvent(name: String, params: Map<String, String>) {
        println("FirebaseAnalytics: Event Logged event: $name properties: $params")
    }

    override suspend fun trackEvent(name: String, properties: Map<String, Any>) {
        firebaseLogEvent(name, properties.mapValues { it.value.toString() })
    }
}