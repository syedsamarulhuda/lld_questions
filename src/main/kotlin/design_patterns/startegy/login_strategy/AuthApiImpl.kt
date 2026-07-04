package design_patterns.startegy.login_strategy

class AuthApiImpl() : AuthApi {

    override suspend fun login(
        username: String,
        password: String
    ): Boolean {
      println("Login username $username password $password")
        return true
    }
}