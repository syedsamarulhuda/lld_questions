package design_patterns.startegy.login_strategy

interface BiometricManager {
    suspend fun authenticate(): Boolean
}