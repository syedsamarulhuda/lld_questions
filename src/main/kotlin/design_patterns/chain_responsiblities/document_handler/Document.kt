package design_patterns.chain_responsiblities.document_handler

data class Document(
    val id: String,
    val content: String,
    var hasSpellingErrors: Boolean,
    var hasGrammarErrors: Boolean,
    var hasPlagiarism: Boolean,
    var managerApproved: Boolean
)