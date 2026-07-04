package design_patterns.factory.LoggerFactory

class CrashlyticsLogger:Logger {

    override fun log(message: String) {
        println("CrashlyticsLogger Log : $message")
    }
}