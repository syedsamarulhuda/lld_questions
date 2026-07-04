package design_patterns.decorater.notification_decorator

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class NotificationViewModel {

    private val scope = CoroutineScope(Dispatchers.Default)

    fun buildNotification(title: String, message: String) {
        scope.launch {
            val notification =
                NotificationBuilder(title = title, message = message)
                    .badge()
                    .sound(true)
                    .vibration(true)
                    .actions("Button")
                    .build()
                    .show()
            println("Notification: $notification")
        }
    }

    fun clear() {
        scope.cancel()
    }
}