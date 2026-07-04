package design_patterns.startegy.login_strategy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {

    val authApi = AuthApiImpl()

    val oauthManager = GoogleOAuthManager()

    val biometricManager = AndroidBiometricManager()

    val ssoManager = CompanySsoManager()

    val authManager = AuthManager(
        UsernamePasswordStrategy(
            username = "",
            password = "",
            api = authApi
        )
    )

    val viewModel = LoginViewModel(
        authManager = authManager,
        api = authApi,
        oauthManager = oauthManager,
        biometricManager = biometricManager,
        ssoManager = ssoManager
    )

    viewModel.loginWithPassword(
        username = "admin",
        password = "1234"
    )

    Thread.sleep(1000)

    viewModel.loginWithOAuth()

    Thread.sleep(1000)

    viewModel.loginWithBiometric()

    Thread.sleep(1000)

    viewModel.loginWithSSO()

    Thread.sleep(1000)

    viewModel.clear()
}