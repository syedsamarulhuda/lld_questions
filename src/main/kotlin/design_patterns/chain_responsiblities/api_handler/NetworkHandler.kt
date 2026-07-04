package design_patterns.chain_responsiblities.api_handler

class NetworkHandler : BaseHandler() {
    override var next: Handler? = null

    override fun handle(request: ApiRequest) {
        makeNetworkCall(request)
    }

    private fun makeNetworkCall(request: ApiRequest) {
        println("Make network call for API:${request.url} with token: ${request.token}")
    }
}