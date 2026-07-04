package design_patterns.factory.adobeExport

interface ExportHandler {

    fun export()
    val type: String
}