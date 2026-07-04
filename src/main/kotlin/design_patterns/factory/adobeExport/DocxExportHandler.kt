package design_patterns.factory.adobeExport

class DocxExportHandler : ExportHandler {

    override val type = "DOCX"

    override fun export() {
        println("Export DOCX")
    }
}