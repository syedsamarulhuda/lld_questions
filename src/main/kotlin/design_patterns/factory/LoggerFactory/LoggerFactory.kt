package design_patterns.factory.LoggerFactory

object LoggerFactory {

    fun getLogger(buildType: BuildType): Logger {

        return when (buildType) {

            BuildType.DEBUG -> {
                ConsoleLogger()
            }

            BuildType.STAGING -> {
                FileLogger()
            }

            BuildType.PRODUCTION -> {
                CrashlyticsLogger()
            }
        }
    }
}