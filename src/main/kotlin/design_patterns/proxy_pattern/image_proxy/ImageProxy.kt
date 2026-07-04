package design_patterns.proxy_pattern.image_proxy

class ImageProxy(private val url: String) : Image {
    @Volatile
    private var realImage: RealImage? = null // not loaded yet

    override fun display() {
        if (realImage == null) {
            synchronized(this) {
                if (realImage == null) { // double-checked locking
                    println("Initialising RealImage Once")
                    realImage = RealImage(url)
                }
            }
        } else {
            println("Calling cached RealImage")
        }
        realImage?.display()
    }
}