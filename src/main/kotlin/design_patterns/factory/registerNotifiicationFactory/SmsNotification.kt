package design_patterns.factory.registerNotifiicationFactory

class SmsNotification : NotificationSender {

    override fun send(message: String) {
        println("Sending SMS notification: $message")
    }
}