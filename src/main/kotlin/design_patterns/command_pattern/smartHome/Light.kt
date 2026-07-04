package design_patterns.command_pattern.smartHome

class Light(
    private val room: String
) {

    private var isOn = false

    fun turnOn() {
        isOn = true
        println("$room light ON")
    }

    fun turnOff() {
        isOn = false
        println("$room light OFF")
    }
}