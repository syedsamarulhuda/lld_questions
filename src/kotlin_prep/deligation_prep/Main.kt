package kotlin_prep.deligation_prep

fun main() {

//    val laserPrinter = LaserPrinter()
//    val officePrinter = OfficePrinter(laserPrinter)
//    officePrinter.print()

    val analytics:Analytics = FirebaseAnalytics()
    val analyticsManager = AnalyticsManager(analytics)
    analyticsManager.log("Login")
}




