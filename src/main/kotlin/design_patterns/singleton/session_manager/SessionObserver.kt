package design_patterns.singleton.session_manager

interface SessionObserver {
    fun onSessionChanged(state: SessionState)
}