package design_patterns.chain_responsiblities.touch_handler

fun main() {

    val chain = GestureHandler()
    chain.setNext(ScrollHandler())
        .setNext(ClickHandler())
        .setNext(ActivityHandler())

    chain.handle(TouchEvent("SWIPE", TouchType.SWIPE))
    chain.handle(TouchEvent("SCROLL", TouchType.SCROLL))
    chain.handle(TouchEvent("CLICK", TouchType.CLICK))
    chain.handle(TouchEvent("UNKNOWN", TouchType.UNKNOWN))
}