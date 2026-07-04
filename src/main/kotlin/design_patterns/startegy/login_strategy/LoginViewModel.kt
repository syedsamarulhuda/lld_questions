package design_patterns.startegy.login_strategy

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authManager: AuthManager,
    private val api: AuthApi,
    private val oauthManager: OAuthManager,
    private val biometricManager: BiometricManager,
    private val ssoManager: SsoManager
) {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun loginWithPassword(
        username: String,
        password: String
    ) {

        authManager.setStrategy(
            UsernamePasswordStrategy(
                username,
                password,
                api
            )
        )

        login()
    }

    fun loginWithOAuth() {

        authManager.setStrategy(
            OAuthStrategy(oauthManager)
        )

        login()
    }

    fun loginWithBiometric() {

        authManager.setStrategy(
            BiometricStrategy(biometricManager)
        )

        login()
    }

    fun loginWithSSO() {

        authManager.setStrategy(
            SsoStrategy(ssoManager)
        )

        login()
    }

    private fun login() {
        scope.launch {

            when (val result = authManager.login()) {

                is AuthResult.Success -> {
                    println("Login Success")
                }

                is AuthResult.Failure -> {
                    println(result.message)
                }
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}