package design_patterns.proxy_pattern.caching_proxy

data class CacheEntry(
    val value: String,
    val expiryTime: Long
)