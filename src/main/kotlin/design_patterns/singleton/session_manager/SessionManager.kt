package design_patterns.singleton.session_manager

object SessionManager {

    private var _token: String? = null
    private var _profile: UserProfile? = null
    private var _permissions: List<String> = emptyList()
    private var currentState: SessionState = SessionState.LoggedOut
    private val observers = mutableSetOf<SessionObserver>()

    @Synchronized
    fun login(
        token: String,
        profile: UserProfile,
        permissions: List<String>
    ) {

        _token = token
        _profile = profile
        _permissions = permissions

        currentState =
            SessionState.LoggedIn(
                token,
                profile,
                permissions
            )

        notifyObservers()
    }

    @Synchronized
    fun logout() {

        _token = null
        _profile = null
        _permissions = emptyList()

        currentState =
            SessionState.LoggedOut

        notifyObservers()
    }

    @Synchronized
    fun addObserver(
        observer: SessionObserver
    ) {

        observers.add(observer)

        // Immediately provide current state
        observer.onSessionChanged(
            currentState
        )
    }

    @Synchronized
    fun removeObserver(
        observer: SessionObserver
    ) {
        observers.remove(observer)
    }

    private fun notifyObservers() {

        val snapshot =
            observers.toList()

        snapshot.forEach {
            it.onSessionChanged(
                currentState
            )
        }
    }

    fun token(): String? = _token

    fun profile(): UserProfile? =
        _profile

    fun permissions(): List<String> =
        _permissions
}