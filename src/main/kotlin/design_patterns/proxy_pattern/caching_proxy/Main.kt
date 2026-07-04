package design_patterns.proxy_pattern.caching_proxy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    val configService = ConfigCachingProxy(
        RemoteConfigService()
    )

    println(configService.getConfig("welcome_message"))
    println(configService.getConfig("welcome_message"))

    delay(6000)

    println(configService.getConfig("welcome_message"))

}