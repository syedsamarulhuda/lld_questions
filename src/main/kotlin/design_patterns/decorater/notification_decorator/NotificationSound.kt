package design_patterns.decorater.notification_decorator

class NotificationSound(
    private val notification: Notification,
    private val isSoundEnabled: Boolean
) : Notification {

    override fun show(): String {
        triggerNotificationSound()
        return notification.show()
    }

    private fun triggerNotificationSound() {
        if (isSoundEnabled.not()) return
        println("Notification Sound Triggered")
    }
}