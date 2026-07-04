package design_patterns.decorater.notification_decorator

class NotificationActionButton(
    private val notification: Notification,
    private val actions: List<String>
) : Notification {
    override fun show(): String {
        val actionStr = actions.joinToString(" | ")
        return "${notification.show()} [$actionStr]"
    }
}