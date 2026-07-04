package design_patterns.startegy.login_strategy

sealed class AuthResult {
    data object Success : AuthResult()

    data class Failure(
        val message: String
    ) : AuthResult()
}