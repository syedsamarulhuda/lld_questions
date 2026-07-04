package design_patterns.decorater.notification_decorator

class NotificationBadge(private val notification: Notification) : Notification {
    override fun show(): String {
        return  "<badge>${notification.show()}</badge>"
    }
}