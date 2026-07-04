package design_patterns.command_pattern.text_editor

class TextEditor {

    private val content = StringBuilder()

    private val formatRanges = mutableListOf<FormatRange>()

    fun insert(text: String, pos: Int) {
        content.insert(pos, text)
    }

    fun delete(pos: Int, len: Int) {
        content.delete(pos, pos + len)
    }

    fun getContent(): String {
        return content.toString()
    }

    fun applyFormat(
        startPos: Int,
        endPos: Int,
        format: TextFormat
    ) {
        formatRanges.removeIf {
            it.start == startPos && it.end == endPos
        }

        formatRanges.add(
            FormatRange(
                startPos,
                endPos,
                format
            )
        )
    }

    fun getFormat(
        startPos: Int,
        endPos: Int
    ): TextFormat {

        return formatRanges
            .firstOrNull {
                it.start == startPos &&
                        it.end == endPos
            }
            ?.format
            ?: TextFormat.NONE
    }
}