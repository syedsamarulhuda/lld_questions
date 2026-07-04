package design_patterns.proxy_pattern.caching_proxy

interface ConfigService {
    suspend fun getConfig(key: String): String
}