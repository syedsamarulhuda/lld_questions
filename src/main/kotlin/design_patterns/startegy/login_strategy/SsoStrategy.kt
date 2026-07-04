package design_patterns.startegy.login_strategy

class SsoStrategy(
    private val ssoManager: SsoManager
) : AuthStrategy {

    override suspend fun authenticate(): AuthResult {

        return if (ssoManager.login()) {
            AuthResult.Success
        } else {
            AuthResult.Failure("SSO failed")
        }
    }
}