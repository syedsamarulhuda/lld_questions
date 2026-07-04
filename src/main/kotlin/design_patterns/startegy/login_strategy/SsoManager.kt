package design_patterns.startegy.login_strategy

interface SsoManager {
    suspend fun authenticate(): String?
    suspend fun login():Boolean
}