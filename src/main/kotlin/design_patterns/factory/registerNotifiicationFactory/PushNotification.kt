package design_patterns.factory.registerNotifiicationFactory

class PushNotification : NotificationSender {

    override fun send(message: String) {
        println("Sending PUSH notification: $message")
    }
}