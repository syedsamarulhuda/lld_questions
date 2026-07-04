package design_patterns.decorater.login_auth

class RetryApiClient(
    private val wrapped: ApiClient,
    private val maxRetries: Int
) : ApiClient {
    override suspend fun request(url: String): String {
        repeat(maxRetries) { attempt ->
            try {
                return wrapped.request(url)
            } catch (e: Exception) {
                if (attempt == maxRetries - 1) throw e
            }
        }
        error("unreachable")
    }
}