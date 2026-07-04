package design_patterns.adapter.adobe_legacy

interface DocumentRepository {

    suspend fun parseDocument(docId: String): DocumentModel
}