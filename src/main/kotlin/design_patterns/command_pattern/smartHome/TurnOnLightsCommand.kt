package design_patterns.command_pattern.smartHome

class TurnOnLightsCommand(
    private val light: Light
) : Command {

    override fun execute() {
        light.turnOn()
    }

    override fun undo() {
        light.turnOff()
    }
}