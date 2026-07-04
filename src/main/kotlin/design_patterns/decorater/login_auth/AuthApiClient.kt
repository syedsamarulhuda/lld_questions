package design_patterns.decorater.login_auth

class AuthApiClient(
    private val wrapped: ApiClient,
    private val tokenProvider: TokenProvider
) : ApiClient {
    override suspend fun request(url: String): String {
        val token = tokenProvider.getToken() ?: tokenProvider.refreshToken()
        return try {
            wrapped.request("$url?token=$token")
        } catch (e: UnauthorizedException) {
            // Existing token rejected — refresh once, retry once with new token
            val newToken = tokenProvider.refreshToken()
            wrapped.request("$url?token=$newToken")
        }
    }
}