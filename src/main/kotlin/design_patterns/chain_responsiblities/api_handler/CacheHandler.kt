package design_patterns.chain_responsiblities.api_handler

class CacheHandler : BaseHandler() {

    override var next: Handler? = null

    override fun handle(request: ApiRequest) {
        if (request.isCacheEnable) {
            getCacheResponse()
            return
        }
        next?.handle(request)
    }

    private fun getCacheResponse() {
        println("Cache Response")
    }
}