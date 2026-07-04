package design_patterns.command_pattern.smartHome

class Door(
    private val name: String
) {

    private var locked = true

    fun lock() {
        locked = true
        println("$name door LOCKED")
    }

    fun unlock() {
        locked = false
        println("$name door UNLOCKED")
    }

    fun isLocked(): Boolean {
        return locked
    }
}