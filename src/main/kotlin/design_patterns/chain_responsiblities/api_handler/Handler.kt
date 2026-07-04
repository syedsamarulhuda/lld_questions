package design_patterns.chain_responsiblities.api_handler

interface Handler {
    var next: Handler?
    fun handle(request: ApiRequest)
}