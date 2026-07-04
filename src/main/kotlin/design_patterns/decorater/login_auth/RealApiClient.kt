package design_patterns.decorater.login_auth

class RealApiClient : ApiClient {
    override suspend fun request(url: String): String {
        // Simulate a 401 when no token is present in the URL
        if (!url.contains("token=") || url.contains("token=null")) {
            throw UnauthorizedException()
        }
        return "response from $url"
    }
}