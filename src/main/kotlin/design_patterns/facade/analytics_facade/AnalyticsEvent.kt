package design_patterns.facade.analytics_facade

data class AnalyticsEvent(
    val name: String,
    val properties: Map<String, String>,
    val timestamp: Long = System.currentTimeMillis()
)