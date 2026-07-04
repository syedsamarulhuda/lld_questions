package design_patterns.command_pattern.smartHome

class SetThermostatCommand(
    private val thermostat: Thermostat,
    private val newTemp: Int
) : Command {

    private var previousTemp = 0

    override fun execute() {

        previousTemp =
            thermostat.getTemperature()

        thermostat.setTemperature(newTemp)
    }

    override fun undo() {
        thermostat.setTemperature(previousTemp)
    }
}