package design_patterns.factory.adobeExport

object AdobeExportFactory {

    private val exporters:
            MutableMap<String, () -> ExportHandler> =
        mutableMapOf()

    fun register(
        creator: () -> ExportHandler
    ) {
        val exporter = creator()
        exporters[exporter.type] = creator
    }

    fun getExporter(
        exportType: String
    ): ExportHandler {

        return exporters[exportType]
            ?.invoke()
            ?: throw IllegalArgumentException(
                "Unsupported Export Type"
            )
    }
}