package design_patterns.chain_responsiblities.api_handler

class AuthHandler : BaseHandler() {

    override var next: Handler? = null

    override fun handle(request: ApiRequest) {
        if (isValidAuthToken(request.token)) {
            println("AutHandler")
            next?.handle(request)
        }
    }

    private fun isValidAuthToken(token: String): Boolean {
        return token == "abc123"
    }
}