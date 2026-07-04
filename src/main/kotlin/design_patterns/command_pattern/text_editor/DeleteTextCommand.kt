package design_patterns.command_pattern.text_editor

class DeleteTextCommand(
    private val editor: TextEditor,
    private val text: String,
    private val position: Int
) : Command {

    private var savedText = ""

    override fun execute() {
        savedText = editor.getContent().substring(position, position + text.length)
        editor.delete(position, text.length)
    }

    override fun undo() {
        editor.insert(savedText, position)
    }
}