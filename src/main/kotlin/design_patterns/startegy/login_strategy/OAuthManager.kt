package design_patterns.startegy.login_strategy

interface OAuthManager {
    suspend fun authenticate(): String?
    suspend fun getAccessToken():String?
}