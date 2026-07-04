package design_patterns.adapter.adobe_legacy

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class DocumentViewModel(val repository: DocumentRepository) {

    private val scope = CoroutineScope(Dispatchers.Default)

    fun parseDocument(docId: String) {
        scope.launch {
            val document = repository.parseDocument(docId)
            println("ID: ${document.id}")
            println("Title: ${document.title}")
            println("Pages: ${document.pages}")
        }
    }

    fun clear() {
        scope.cancel()
    }
}