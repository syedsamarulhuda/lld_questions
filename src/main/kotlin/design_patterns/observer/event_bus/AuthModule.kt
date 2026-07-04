package design_patterns.observer.event_bus

object AuthModule {
    fun login(userId: String) {
        println("AuthModule: logging in $userId")
        EventBus.publish(LoginEvent(userId))
    }

    fun logout(userId: String) {
        println("AuthModule: logging out $userId")
        EventBus.publish(LogoutEvent(userId))
    }
}