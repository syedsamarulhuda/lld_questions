package design_patterns.command_pattern.text_editor

class FormatTextCommand(
    private val editor: TextEditor,
    private val startPos: Int,
    private val endPos: Int,
    private val format: TextFormat
) : Command {

    private var previousFormat = TextFormat.NONE

    override fun execute() {

        previousFormat =
            editor.getFormat(startPos, endPos)

        editor.applyFormat(
            startPos,
            endPos,
            format
        )
    }

    override fun undo() {

        editor.applyFormat(
            startPos,
            endPos,
            previousFormat
        )
    }
}