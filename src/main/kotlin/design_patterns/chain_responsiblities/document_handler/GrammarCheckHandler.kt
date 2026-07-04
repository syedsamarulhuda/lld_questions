package design_patterns.chain_responsiblities.document_handler

class GrammarCheckHandler : BaseHandler() {

    override fun handle(document: Document) {
        val documentAfterGrammarCheck = checkSGrammar(document)

        if (documentAfterGrammarCheck.hasGrammarErrors) {
            println("Grammar check Failed")
            return
        }
        println("Grammar check Passed")
        next?.handle(document)
    }

    private fun checkSGrammar(document: Document): Document {
        return document.apply {
            hasGrammarErrors = !document.content.contains("I am an Engineer.")
        }
    }
}