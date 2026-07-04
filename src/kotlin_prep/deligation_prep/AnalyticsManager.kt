package kotlin_prep.deligation_prep

class AnalyticsManager(
    analytics: Analytics
) : Analytics by analytics {

    override fun log(event: String) {
        println("Tracking...")
    }
}