package design_patterns.chain_responsiblities.api_handler

import java.util.concurrent.atomic.AtomicInteger

class RateLimitHandler : BaseHandler() {

    companion object {
        private const val MAX_REQUESTS = 5
        private val requestCount = AtomicInteger(0)
    }


    override var next: Handler? = null

    override fun handle(request: ApiRequest) {
        val count = requestCount.incrementAndGet()

        if (count > MAX_REQUESTS) {
            println("Rate limit exceeded — request $count rejected")
            return
        }

        println("Request $count of $MAX_REQUESTS allowed")
        next?.handle(request)
    }
}