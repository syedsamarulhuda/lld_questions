package design_patterns.factory.LoggerFactory


/**
 * Microsoft — Logger Factory with multiple active loggers
 *
 * Design a logging framework where log output can be Console, File,
 * or Remote. Multiple loggers can be active simultaneously
 * — e.g. Console + Remote both receive the same log event.
 * Pure Factory is not sufficient here — think about what pattern to combine it with.
 *
 */
fun main() {

    println("##DATA Design Patterns")

    val logger = LoggerFactory.getLogger(BuildType.DEBUG)

    logger.log("Application started")

}




