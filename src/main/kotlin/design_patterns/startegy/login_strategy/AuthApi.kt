package design_patterns.startegy.login_strategy

interface AuthApi {
    suspend fun login(
        username: String,
        password: String
    ): Boolean
}