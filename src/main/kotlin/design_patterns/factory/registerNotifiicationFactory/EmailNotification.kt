package design_patterns.factory.registerNotifiicationFactory

class EmailNotification : NotificationSender {

    override fun send(message: String) {
        println("Sending EMAIL notification: $message")
    }
}