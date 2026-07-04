package design_patterns.singleton.thread_safe_network_client

class NetworkClient private constructor(
    private val config: NetworkConfig
) {

    init {
        println(
            "Network Client Created " +
            "baseUrl=${config.baseUrl}"
        )
    }

    fun makeRequest(
        endpoint: String
    ) {

        println(
            "Calling ${config.baseUrl}/$endpoint " +
            "timeout=${config.timeout}"
        )
    }

    companion object {

        @Volatile
        private var INSTANCE: NetworkClient? = null

        fun initialize(
            baseUrl: String,
            timeout: Long
        ) {

            if (INSTANCE == null) {

                synchronized(this) {

                    if (INSTANCE == null) {

                        INSTANCE =
                            NetworkClient(
                                NetworkConfig(
                                    baseUrl,
                                    timeout
                                )
                            )
                    }
                }
            }
        }

        fun getInstance(): NetworkClient {

            return INSTANCE
                ?: throw IllegalStateException(
                    "NetworkClient not initialized"
                )
        }
    }
}