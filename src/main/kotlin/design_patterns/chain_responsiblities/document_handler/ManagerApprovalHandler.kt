package design_patterns.chain_responsiblities.document_handler

class ManagerApprovalHandler : BaseHandler() {
    override fun handle(document: Document) {
        val checkAfterManagerApproval = checkForManagerApproval(document)
        if (checkAfterManagerApproval.managerApproved) {
            println("Manager Approved the document")
        }

    }

    private fun checkForManagerApproval(document: Document): Document {

        return document.apply {
            managerApproved = !hasPlagiarism && !hasSpellingErrors && !hasGrammarErrors
        }
    }
}