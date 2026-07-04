package design_patterns.adapter.adobe_legacy

class LegacyDocumentParser {
    fun parseDocument(docId: String): String {
        return """<document>
            <id>$docId</id>
            <title>Adobe Doc</title>
            <pages>10</pages>
        </document>"""
    }
}