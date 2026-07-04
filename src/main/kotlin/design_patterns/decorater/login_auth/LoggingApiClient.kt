package design_patterns.decorater.login_auth

class LoggingApiClient(private val wrapped: ApiClient) : ApiClient {
    override suspend fun request(url: String): String {
        println("Requesting: $url")
        val result = wrapped.request(url)
        println("Response: $result")
        return result
    }
}