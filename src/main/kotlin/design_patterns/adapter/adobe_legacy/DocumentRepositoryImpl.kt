package design_patterns.adapter.adobe_legacy

class DocumentRepositoryImpl(private val documentParser: DocumentParser) : DocumentRepository {

    override suspend fun parseDocument(docId: String) = documentParser.parseDocument(docId)

}