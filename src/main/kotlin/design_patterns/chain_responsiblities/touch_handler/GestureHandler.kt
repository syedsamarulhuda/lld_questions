package design_patterns.chain_responsiblities.touch_handler

import BaseHandler


class GestureHandler : BaseHandler() {

    override fun handle(touchEvent: TouchEvent) {
        if (touchEvent.type == TouchType.SWIPE) {
            performSwipe(touchEvent.name)
            return
        }
        next?.handle(touchEvent)
    }

    private fun performSwipe(typeName: String) {
        println("Performing $typeName")
    }

}