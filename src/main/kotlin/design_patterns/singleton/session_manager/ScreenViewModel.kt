package design_patterns.singleton.session_manager

class ScreenViewModel : SessionObserver {

    init {
        SessionManager.addObserver(this)
    }

    override fun onSessionChanged(
        state: SessionState
    ) {

        when (state) {

            is SessionState.LoggedIn -> {
                println("Logged In")
            }

            SessionState.LoggedOut -> {
                println(
                    "Navigate To Login"
                )
            }

            SessionState.Loading -> {
                println("Loading")
            }
        }
    }

    fun destroy() {
        SessionManager.removeObserver(this)
    }

    fun logout() = SessionManager.logout()

    fun login(token: String, userProfile: UserProfile, permissions: List<String>) =
        SessionManager.login(token = token, profile = userProfile, permissions = permissions)
}