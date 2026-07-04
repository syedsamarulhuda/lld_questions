package design_patterns.chain_responsiblities.touch_handler

import BaseHandler

class ActivityHandler : BaseHandler() {

    override fun handle(touchEvent: TouchEvent) {
        activityHandler(touchEvent.name)
    }

    private fun activityHandler(touchTypeName: String) {
        println("Handling Activity:$touchTypeName")
    }
}