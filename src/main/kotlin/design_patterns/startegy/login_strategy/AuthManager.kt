package design_patterns.startegy.login_strategy

class AuthManager(
    private var strategy: AuthStrategy
) {

    fun setStrategy(
        strategy: AuthStrategy
    ) {
        this.strategy = strategy
    }

    suspend fun login(): AuthResult {
        return strategy.authenticate()
    }
}