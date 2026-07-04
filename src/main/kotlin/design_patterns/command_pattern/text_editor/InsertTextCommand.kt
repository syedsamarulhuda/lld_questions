package design_patterns.command_pattern.text_editor

class InsertTextCommand(
    private val editor: TextEditor,
    private val text: String,
    private val position: Int
) : Command {
    override fun execute() {
        editor.insert(text, position)
    }

    override fun undo() {
        editor.delete(position, text.length)
    }
}