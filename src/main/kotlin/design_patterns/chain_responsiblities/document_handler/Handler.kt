package design_patterns.chain_responsiblities.document_handler

interface Handler {
    var next: Handler?
    fun handle(document: Document)
}