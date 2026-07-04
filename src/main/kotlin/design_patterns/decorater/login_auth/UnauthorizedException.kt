package design_patterns.decorater.login_auth

class UnauthorizedException(
    message: String = "User is not authorized"
) : Exception(message)