package design_patterns.decorater.login_auth

class DefaultTokenProvider : TokenProvider {

    private var token: String? = null

    override fun getToken(): String? {
        return token
    }

    override fun refreshToken(): String {
        // Mock API call
        token = "new_access_token_${System.currentTimeMillis()}"
        return token!!
    }

    override fun clearToken() {
        token = null
    }
}