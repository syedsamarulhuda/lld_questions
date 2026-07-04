package design_patterns.builder.network_builder

class NetworkRequest(
    val url: String,
    val method: HttpMethod,
    val headers: Map<String, String>,
    val timeoutSeconds: Int,
    val retryCount: Int,
    val body: String? = null
) {

    override fun toString(): String {
        return """
        NetworkRequest(
            url=$url,
            method=$method,
            headers=$headers,
            timeout=${timeoutSeconds}s,
            retryCount=$retryCount,
            body=$body
        )
    """.trimIndent()
    }

    class Builder {

        private var url: String = ""
        private var method: HttpMethod = HttpMethod.GET
        private val headers = mutableMapOf<String, String>()
        private var timeoutSeconds: Int = 30
        private var retryCount: Int = 0
        private var body: String? = null

        fun url(url: String): Builder {
            this.url = url
            return this
        }

        fun method(method: HttpMethod): Builder {
            this.method = method
            return this
        }

        fun header(
            key: String,
            value: String
        ): Builder {
            headers[key] = value
            return this
        }

        fun timeout(seconds: Int): Builder {
            timeoutSeconds = seconds
            return this
        }

        fun retryCount(count: Int): Builder {
            retryCount = count
            return this
        }

        fun body(body: String): Builder {
            this.body = body
            return this
        }

        fun build(): NetworkRequest {

            require(url.isNotBlank()) {
                "URL cannot be empty"
            }

            if (body != null && method != HttpMethod.POST && method != HttpMethod.PUT) {
                throw IllegalArgumentException("Body only allowed for POST/PUT requests")
            }

            return NetworkRequest(
                url = url,
                method = method,
                headers = headers.toMap(),
                timeoutSeconds = timeoutSeconds,
                retryCount = retryCount
            )
        }
    }
}