package design_patterns.proxy_pattern.paywall_proxy

interface DocumentReader {
    fun readPage(pageNumber: Int): String
}