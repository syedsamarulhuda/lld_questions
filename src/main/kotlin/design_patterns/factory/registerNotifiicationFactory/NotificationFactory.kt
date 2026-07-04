package design_patterns.factory.registerNotifiicationFactory

object NotificationFactory {

    private val creators = mutableMapOf<String, () -> NotificationSender>()

    fun register(
        type: String,
        creator: () -> NotificationSender
    ) {
        creators[type] = creator
    }

    fun create(type: String): NotificationSender {

        return creators[type]?.invoke()
            ?: throw IllegalArgumentException(
                "Unknown notification type: $type"
            )
    }
}