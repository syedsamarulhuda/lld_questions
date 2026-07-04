package design_patterns.factory.adobeExport

class PngExportHandler:ExportHandler {

    override val type = "PNG"

    override fun export() {
        println("Export PNG")
    }
}