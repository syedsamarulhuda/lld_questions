package design_patterns.factory.adobeExport

class PdfExportHandler:ExportHandler {

    override val type = "PDF"

    override fun export() {
        println("Export PDF")
    }
}