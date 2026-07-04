package design_patterns.command_pattern.text_editor

interface Command {
    fun execute()
    fun undo()
}