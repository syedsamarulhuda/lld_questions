package design_patterns.command_pattern.smartHome

class LockDoorCommand(
    private val door: Door,
    private val lock: Boolean
) : Command {

    private var previousState = true

    override fun execute() {

        previousState =
            door.isLocked()

        if (lock) {
            door.lock()
        } else {
            door.unlock()
        }
    }

    override fun undo() {

        if (previousState) {
            door.lock()
        } else {
            door.unlock()
        }
    }
}