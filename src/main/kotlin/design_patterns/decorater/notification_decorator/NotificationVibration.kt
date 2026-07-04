package design_patterns.decorater.notification_decorator

class NotificationVibration(
    private val notification: Notification,
    private val isVibrationEnabled: Boolean
) :
    Notification {
    override fun show(): String {
        vibrateInNotification()
        return notification.show()
    }

    private fun vibrateInNotification() {

        if (isVibrationEnabled.not()) return

        println("Vibrating On Notification")

    }
}