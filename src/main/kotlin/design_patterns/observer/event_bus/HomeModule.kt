package design_patterns.observer.event_bus

object HomeModule {
    private val loginObserver = EventObserver<LoginEvent> { event ->
        println("HomeModule: welcome ${event.userId}")
    }

    private val logoutObserver = EventObserver<LogoutEvent> { event ->
        println("HomeModule: goodbye ${event.userId}")
    }

    fun init() {
        EventBus.subscribe(LoginEvent::class, loginObserver)
        EventBus.subscribe(LogoutEvent::class, logoutObserver)
    }

    fun destroy() {
        EventBus.unsubscribe(LoginEvent::class, loginObserver)
        EventBus.unsubscribe(LogoutEvent::class, logoutObserver)
    }
}