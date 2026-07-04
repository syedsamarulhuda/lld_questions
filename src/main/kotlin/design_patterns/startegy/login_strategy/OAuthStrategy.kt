package design_patterns.startegy.login_strategy

class OAuthStrategy(
    private val oauthManager: OAuthManager
) : AuthStrategy {

    override suspend fun authenticate(): AuthResult {
        return try {
            oauthManager.authenticate()

            val token = oauthManager.getAccessToken()

            if (token != null) {
                AuthResult.Success
            } else {
                AuthResult.Failure("OAuth failed")
            }

        } catch (e: Exception) {
            AuthResult.Failure(e.message ?: "OAuth error")
        }
    }
}