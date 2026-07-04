package design_patterns.proxy_pattern.image_proxy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main()= runBlocking {

    val image = ImageProxy("https://cdn.adobe.com/photo.jpg")

    image.display()
    image.display()
    delay(1000)
    image.display()
    delay(2000)
    image.display()
}