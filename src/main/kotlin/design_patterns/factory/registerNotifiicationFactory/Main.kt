package design_patterns.factory.registerNotifiicationFactory

fun main() {

    NotificationModule.registerNotificationChannels()

    val notification =
        NotificationFactory.create("EMAIL")

    notification.send("EMAIL sent")

}




