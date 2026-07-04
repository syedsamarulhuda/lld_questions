package design_patterns.command_pattern.smartHome

fun main() {

    val bedroomLight =
        Light("Bedroom")

    val thermostat =
        Thermostat()

    val frontDoor =
        Door("Front")

    val history =
        CommandHistory()

    val morningRoutine =
        MacroCommand(
            listOf(
                TurnOnLightsCommand(
                    bedroomLight
                ),
                SetThermostatCommand(
                    thermostat,
                    22
                ),
                LockDoorCommand(
                    frontDoor,
                    false
                )
            )
        )

    history.execute(
        morningRoutine
    )

    println("Undoing routine")

    history.undo()
}