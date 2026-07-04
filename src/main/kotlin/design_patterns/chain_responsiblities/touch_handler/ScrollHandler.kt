package design_patterns.chain_responsiblities.touch_handler

import BaseHandler

class ScrollHandler : BaseHandler() {

    override fun handle(touchEvent: TouchEvent) {
        if (touchEvent.type == TouchType.SCROLL) {
            performScroll(touchEvent.name)
            return
        }
        next?.handle(touchEvent)
    }

    private fun performScroll(touchTypeName: String) {
        println("Performing ${touchTypeName}")
    }

}