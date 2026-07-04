package design_patterns.startegy.login_strategy

class GoogleOAuthManager : OAuthManager {

    override suspend fun authenticate(): String? {

        println("Launching Google Sign-In")

        // Launch Google Sign-In SDK

        return "access_token"
    }

    override suspend fun getAccessToken(): String? {
        return "ABCD-${System.currentTimeMillis()}"
    }
}