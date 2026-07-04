package design_patterns.decorater.adobe_editor

class UnderlineDecorator(private val formatter: TextFormatter) : TextFormatter {

    override fun format(): String {
        return "<ul>${formatter.format()}</ul>"
    }
}