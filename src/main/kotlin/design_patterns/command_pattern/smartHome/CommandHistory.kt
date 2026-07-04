package design_patterns.command_pattern.smartHome

class CommandHistory {

    private val history =
        ArrayDeque<Command>()

    fun execute(
        command: Command
    ) {

        command.execute()

        history.addLast(command)
    }

    fun undo() {

        if (history.isEmpty()) {
            return
        }

        history.removeLast().undo()
    }
}