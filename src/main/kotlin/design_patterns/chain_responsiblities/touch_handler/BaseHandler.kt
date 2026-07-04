import design_patterns.chain_responsiblities.touch_handler.Handler


abstract class BaseHandler : Handler {
    override var next: Handler? = null
    
    fun setNext(handler: BaseHandler): BaseHandler {
        next = handler
        return handler
    }
}