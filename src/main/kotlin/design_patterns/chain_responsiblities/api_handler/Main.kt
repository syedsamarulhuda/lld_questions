package design_patterns.chain_responsiblities.api_handler

fun main() {

    val auth = AuthHandler()
    auth.setNext(CacheHandler())        // returns CacheHandler
        .setNext(RateLimitHandler())    // called on CacheHandler
        .setNext(LoggingHandler())      // called on RateLimitHandler
        .setNext(NetworkHandler())

    repeat(7) { index ->
        println("\n--- Request ${index + 1} ---")
        auth.handle(
            ApiRequest(
                url = "https://api.test.com",
                token = "abc123",
                isCacheEnable = false
            )
        )
    }

}