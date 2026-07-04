package design_patterns.singleton.analytics_manager

data class AnalyticsEvent(
    val name: String,
    val properties: Map<String, String>,
    val timestamp: Long = System.currentTimeMillis()
)