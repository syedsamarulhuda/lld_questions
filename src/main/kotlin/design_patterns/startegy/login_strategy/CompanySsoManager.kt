package design_patterns.startegy.login_strategy

class CompanySsoManager : SsoManager {

    override suspend fun authenticate(): String? {

        println("Redirecting to Okta Login")

        return "sso_token"
    }

    override suspend fun login(): Boolean {
        println("Okta Login")
        return true
    }
}