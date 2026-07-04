package design_patterns.decorater.login_auth

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class LoginViewModel(private val tokenProvider: TokenProvider) {

    private val scope = CoroutineScope(Dispatchers.Default)

    fun makeLoginApiCall(url: String) {
        scope.launch {
            val client: ApiClient = LoggingApiClient(
                RetryApiClient(
                    AuthApiClient(RealApiClient(), tokenProvider),
                    maxRetries = 3
                )
            )
            client.request(url)
        }
    }

    fun clear() {
        scope.cancel()
    }
}