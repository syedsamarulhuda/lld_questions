package design_patterns.factory.LoggerFactory

class ConsoleLogger : Logger {
    override fun log(message: String) {
        println("ConsoleLogger Log : $message")
    }
}