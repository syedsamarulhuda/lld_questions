package design_patterns.chain_responsiblities.api_handler

abstract class BaseHandler : Handler {
    override var next: Handler? = null
    
    fun setNext(handler: BaseHandler): BaseHandler {
        next = handler
        return handler // enables chaining
    }
}