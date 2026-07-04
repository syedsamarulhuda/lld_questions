package design_patterns.chain_responsiblities.touch_handler

import BaseHandler

class ClickHandler : BaseHandler() {

    override fun handle(touchEvent: TouchEvent) {
        if (touchEvent.type == TouchType.CLICK) {
            performClick(touchEvent.name)
            return
        }
        next?.handle(touchEvent)
    }

    private fun performClick(touchTypeName: String) {
        println("Performing $touchTypeName")
    }
}