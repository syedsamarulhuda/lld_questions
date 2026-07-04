package design_patterns.chain_responsiblities.document_handler

fun main() {
    val chain = SpellCheckHandler()
    chain.setNext(GrammarCheckHandler())
        .setNext(PlagiarismCheckHandler())
        .setNext(ManagerApprovalHandler())

    // Document 1 — should pass all checks
    println("--- Document 1 (clean) ---")
    chain.handle(Document(
        id = "001",
        content = "My Name Is Samar.I am an Engineer.My Own Idea",
        hasSpellingErrors = false,
        hasGrammarErrors = false,
        hasPlagiarism = false,
        managerApproved = false
    ))

    // Document 2 — should fail at spell check
    println("\n--- Document 2 (errors) ---")
    chain.handle(Document(
        id = "002",
        content = "Random content with no match",
        hasSpellingErrors = false,
        hasGrammarErrors = false,
        hasPlagiarism = false,
        managerApproved = false
    ))
}