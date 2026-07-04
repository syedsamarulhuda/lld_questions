package design_patterns.decorater.adobe_editor

class TextFormatterBuilder(private val text: String) {
    private var formatter: TextFormatter = PlainText(text)

    fun bold(): TextFormatterBuilder {
        formatter = BoldDecorator(formatter)
        return this
    }

    fun italic(): TextFormatterBuilder {
        formatter = ItalicDecorator(formatter)
        return this
    }

    fun underline(): TextFormatterBuilder {
        formatter = UnderlineDecorator(formatter)
        return this
    }

    fun color(color: String): TextFormatterBuilder {
        formatter = ColorDecorator(formatter, color)
        return this
    }

    fun build(): TextFormatter = formatter
}