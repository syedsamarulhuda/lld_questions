package design_patterns.chain_responsiblities.api_handler

class LoggingHandler : BaseHandler() {
    override var next: Handler? = null

    override fun handle(request: ApiRequest) {
        println("Log API URl : ${request.url}")
        next?.handle(request)
    }

}