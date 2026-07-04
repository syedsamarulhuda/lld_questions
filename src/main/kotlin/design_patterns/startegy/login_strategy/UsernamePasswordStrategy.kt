package design_patterns.startegy.login_strategy

class UsernamePasswordStrategy(
    private val username: String,
    private val password: String,
    private val api: AuthApi
) : AuthStrategy {

    override suspend fun authenticate(): AuthResult {
        return try {
            val success = api.login(username, password)

            if (success) {
                AuthResult.Success
            } else {
                AuthResult.Failure("Invalid credentials")
            }

        } catch (e: Exception) {
            AuthResult.Failure(e.message ?: "Unknown error")
        }
    }
}