package design_patterns.adapter.adobe_legacy

interface DocumentParser {
   suspend fun parseDocument(docId: String): DocumentModel
}