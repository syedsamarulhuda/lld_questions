package design_patterns.proxy_pattern.caching_proxy

class ConfigCachingProxy(
    private val remoteConfigService: ConfigService,
    private val ttlMillis: Long = 5000
) : ConfigService {

    private val cache = mutableMapOf<String, CacheEntry>()

    override suspend fun getConfig(key: String): String {
        val currentTime = System.currentTimeMillis()

        val cachedEntry = cache[key]

        if (cachedEntry != null &&
            currentTime < cachedEntry.expiryTime
        ) {
            println("Cache hit for '$key'")
            return cachedEntry.value
        }

        println("Cache miss for '$key'")

        val value = remoteConfigService.getConfig(key)

        cache[key] = CacheEntry(
            value = value,
            expiryTime = currentTime + ttlMillis
        )

        return value
    }
}