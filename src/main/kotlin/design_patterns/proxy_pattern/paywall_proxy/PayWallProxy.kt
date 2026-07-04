package design_patterns.proxy_pattern.paywall_proxy

class PayWallProxy(
    private val user: User
) : DocumentReader {

    @Volatile
    private var realDocumentReader: RealDocumentReader? = null

    override fun readPage(pageNumber: Int): String {

        if (!user.isPremiumUser && pageNumber > 3) {
            return "Hi! ${user.name}. Page $pageNumber is available for Premium users only."
        }

        val reader = realDocumentReader ?: synchronized(this) {
            realDocumentReader ?: RealDocumentReader().also {
                println("Initializing RealDocumentReader")
                realDocumentReader = it
            }
        }

        return reader.readPage(pageNumber)
    }
}