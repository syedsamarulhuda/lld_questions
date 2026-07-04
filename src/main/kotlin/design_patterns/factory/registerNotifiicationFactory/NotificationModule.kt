package design_patterns.factory.registerNotifiicationFactory

object NotificationModule {

    fun registerNotificationChannels() {

        NotificationFactory.register("PUSH", { PushNotification() } )

        NotificationFactory.register("SMS") {
            SmsNotification()
        }

        NotificationFactory.register("EMAIL") {
            EmailNotification()
        }
    }
}