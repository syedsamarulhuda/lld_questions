package design_patterns.singleton.session_manager

sealed class SessionState {
    
    // User is logged in — has token, profile, permissions
    data class LoggedIn(
        val token: String,
        val profile: UserProfile,
        val permissions: List<String>
    ) : SessionState()
    
    // User is logged out — no data
    object LoggedOut : SessionState()
    
    // Optional — session is being validated/loading
    object Loading : SessionState()
}