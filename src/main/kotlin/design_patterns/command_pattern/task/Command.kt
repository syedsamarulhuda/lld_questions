package design_patterns.command_pattern.task

interface Command {
    val taskId: Int
    var status: TaskStatus
    suspend fun execute()
    fun cancel()
    fun retry()
}