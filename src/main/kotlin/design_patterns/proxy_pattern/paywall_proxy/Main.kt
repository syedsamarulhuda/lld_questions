package design_patterns.proxy_pattern.paywall_proxy

import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    val freeUser = PayWallProxy(
        user = User(name = "Sam", isPremiumUser = false)
    )

    val premiumUser = PayWallProxy(
        user = User(name = "Sid", isPremiumUser = true)
    )

    println("----- Free User -----")
    println(freeUser.readPage(1))
    println(freeUser.readPage(3))
    println(freeUser.readPage(5))

    println()

    println("----- Premium User -----")
    println(premiumUser.readPage(1))
    println(premiumUser.readPage(3))
    println(premiumUser.readPage(5))

}