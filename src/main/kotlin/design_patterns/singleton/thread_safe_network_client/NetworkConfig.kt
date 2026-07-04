package design_patterns.singleton.thread_safe_network_client

data class NetworkConfig(
    val baseUrl: String,
    val timeout: Long
)