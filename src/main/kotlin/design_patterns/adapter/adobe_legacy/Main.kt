package design_patterns.adapter.adobe_legacy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val legacyDocumentParser = LegacyDocumentParser()
        val adapter = LegacyXmlDocumentAdapter(legacyDocumentParser)
        val repository: DocumentRepository = DocumentRepositoryImpl(adapter)
        val viewModel = DocumentViewModel(repository)
        viewModel.parseDocument("321456")
        delay(1000)
        viewModel.clear()
    }
}