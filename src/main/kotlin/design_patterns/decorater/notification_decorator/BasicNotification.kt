package design_patterns.decorater.notification_decorator

class BasicNotification(
    private val title: String,
    private val message: String
) : Notification {
    override fun show() = "[$title]: $message"
}