package design_patterns.decorater.login_auth

interface TokenProvider {
    fun getToken(): String?
    fun refreshToken(): String
    fun clearToken()
}