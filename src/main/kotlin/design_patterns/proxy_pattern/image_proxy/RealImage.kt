package design_patterns.proxy_pattern.image_proxy

class RealImage(private val url: String) : Image {
    init {
        println("Loading image from $url")
    }
    override fun display() = println("Displaying $url")
}
