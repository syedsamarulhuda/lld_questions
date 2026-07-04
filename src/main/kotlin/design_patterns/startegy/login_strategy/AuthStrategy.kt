package design_patterns.startegy.login_strategy

interface AuthStrategy {
    suspend fun authenticate(): AuthResult
}