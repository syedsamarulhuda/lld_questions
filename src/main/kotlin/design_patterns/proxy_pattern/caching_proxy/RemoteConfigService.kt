package design_patterns.proxy_pattern.caching_proxy

import kotlinx.coroutines.delay

class RemoteConfigService : ConfigService {

    override suspend fun getConfig(key: String): String {
        println("Fetching '$key' from network...")
        delay(500)

        return "value_for_$key"
    }
}