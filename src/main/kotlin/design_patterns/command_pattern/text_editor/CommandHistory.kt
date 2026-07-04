package design_patterns.command_pattern.text_editor

class CommandHistory {
    private val undoStack = ArrayDeque<Command>()
    private val redoStack = ArrayDeque<Command>()

    @Synchronized
    fun execute(command: Command) {
        command.execute()
        undoStack.addLast(command)
        redoStack.clear()
    }

    @Synchronized
    fun undo() {
        if (undoStack.isEmpty()) return
        val cmd = undoStack.removeLast()
        cmd.undo()
        redoStack.addLast(cmd)
    }

    @Synchronized
    fun redo() {
        if (redoStack.isEmpty()) return
        val cmd = redoStack.removeLast()
        cmd.execute()
        undoStack.addLast(cmd)
    }
}
