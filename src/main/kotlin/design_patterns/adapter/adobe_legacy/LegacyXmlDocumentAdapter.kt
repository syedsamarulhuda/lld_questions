package design_patterns.adapter.adobe_legacy

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LegacyXmlDocumentAdapter(private val legacyDocumentParser: LegacyDocumentParser) : DocumentParser {


    override suspend fun parseDocument(docId: String): DocumentModel {
        return withContext(Dispatchers.IO) {
            val xml = legacyDocumentParser.parseDocument(docId)
            parseXml(xml)
        }
    }

    private fun parseXml(xml: String): DocumentModel {
        val id = xml.substringAfter("<id>").substringBefore("</id>")
        val title = xml.substringAfter("<title>").substringBefore("</title>")
        val pages = xml.substringAfter("<pages>").substringBefore("</pages>").trim().toInt()
        return DocumentModel(id, title, pages)
    }

}