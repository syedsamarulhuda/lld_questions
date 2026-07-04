package design_patterns.decorater.notification_decorator

class NotificationBuilder(
    private val title: String,
    private val message: String
) {

    private var basicNotification: Notification = BasicNotification(title, message)

    fun badge(): NotificationBuilder {
        basicNotification = NotificationBadge(basicNotification)
        return this
    }

    fun sound(isSoundEnabled: Boolean = false): NotificationBuilder {
        basicNotification = NotificationSound(basicNotification, isSoundEnabled)
        return this
    }

    fun vibration(isVibrationEnabled: Boolean = false): NotificationBuilder {
        basicNotification = NotificationVibration(basicNotification, isVibrationEnabled)
        return this
    }

    fun actions(vararg actions: String): NotificationBuilder {
        basicNotification = NotificationActionButton(basicNotification, actions.toList())
        return this
    }

    fun build(): Notification = basicNotification
}