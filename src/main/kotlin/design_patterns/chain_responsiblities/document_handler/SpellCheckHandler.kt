package design_patterns.chain_responsiblities.document_handler

class SpellCheckHandler : BaseHandler() {
    override fun handle(document: Document) {
        val documentAfterSpellCheck = checkSpell(document)

        if (documentAfterSpellCheck.hasSpellingErrors) {
            println("Spell check Failed")
            return
        }
        println("Spell check Passed")
        next?.handle(document)
    }

    private fun checkSpell(document: Document): Document {
        return document.apply {
            hasSpellingErrors = !document.content.contains("My Name Is Samar.")
        }
    }
}