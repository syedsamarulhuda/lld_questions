package design_patterns.factory.adobeExport


/**
 *  Design a factory for Adobe's document editor that creates the right
 *  exporter based on user selection. Supports PDF, DOCX, PNG. Factory
 *  should be registry-based and OCP compliant — adding CSV should require
 *  zero changes to the factory itself.
 */
fun main() {
    ExportRegistry.registerAll()
    val exportHandler: ExportHandler = AdobeExportFactory.getExporter("PDF")
    exportHandler.export()
}