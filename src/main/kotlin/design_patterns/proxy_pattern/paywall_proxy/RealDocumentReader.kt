package design_patterns.proxy_pattern.paywall_proxy

class RealDocumentReader:DocumentReader {
    override fun readPage(pageNumber: Int): String {
        return "Read Page Number : $pageNumber"
    }
}