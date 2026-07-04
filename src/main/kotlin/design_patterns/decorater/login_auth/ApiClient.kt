package design_patterns.decorater.login_auth

interface ApiClient {
    suspend fun request(url: String): String
}
