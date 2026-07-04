package design_patterns.command_pattern.smartHome

interface Command {
    fun execute()
    fun undo()
}