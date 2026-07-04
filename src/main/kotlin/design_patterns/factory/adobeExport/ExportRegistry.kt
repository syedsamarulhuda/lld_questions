package design_patterns.factory.adobeExport

object ExportRegistry {

    fun registerAll() {

        AdobeExportFactory.register { PdfExportHandler() }

        AdobeExportFactory.register { DocxExportHandler() }

        AdobeExportFactory.register { PngExportHandler() }
    }
}