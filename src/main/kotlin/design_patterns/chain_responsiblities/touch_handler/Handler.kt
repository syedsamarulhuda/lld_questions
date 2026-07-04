package design_patterns.chain_responsiblities.touch_handler

interface Handler {
    var next: Handler?
    fun handle(touchEvent: TouchEvent)
}