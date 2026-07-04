package design_patterns.chain_responsiblities.document_handler

class PlagiarismCheckHandler : BaseHandler() {

    override fun handle(document: Document) {
        val documentAfterPlagiarismCheck = checkPlagiarism(document)

        if (documentAfterPlagiarismCheck.hasPlagiarism) {
            println("Plagiarism check failed")
            return
        }
        println("Plagiarism check passed")
        next?.handle(document)

    }

    private fun checkPlagiarism(document: Document): Document {
        return document.apply {
            hasPlagiarism = !document.content.contains("My Own Idea")
        }
    }
}