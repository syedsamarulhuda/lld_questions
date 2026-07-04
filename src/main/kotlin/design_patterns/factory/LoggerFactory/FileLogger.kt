package design_patterns.factory.LoggerFactory

class FileLogger:Logger {

    override fun log(message: String) {
        println("FileLogger Log : $message")
    }
}