package design_patterns.command_pattern.text_editor

data class FormatRange(
    val start: Int,
    val end: Int,
    var format: TextFormat
)