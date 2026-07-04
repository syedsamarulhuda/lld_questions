package design_patterns.command_pattern.text_editor



fun main() {
    val editor = TextEditor()
    val history = CommandHistory()

    // Insert
    history.execute(InsertTextCommand(editor, "Hello", 0))
    history.execute(InsertTextCommand(editor, " World", 5))
    println(editor.getContent()) // Hello World

    // Format
    history.execute(FormatTextCommand(editor, 0, 5, TextFormat.BOLD))
    println(editor.getFormat(0, 5)) // BOLD

    // Delete
    history.execute(DeleteTextCommand(editor, " World", 5))
    println(editor.getContent()) // Hello

    // Undo delete
    history.undo()
    println(editor.getContent()) // Hello World

    // Undo format
    history.undo()
    println(editor.getFormat(0, 5)) // NONE

    // Redo format
    history.redo()
    println(editor.getFormat(0, 5)) // BOLD
}