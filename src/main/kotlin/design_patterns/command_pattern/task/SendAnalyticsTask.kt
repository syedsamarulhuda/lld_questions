package design_patterns.command_pattern.task

class SendAnalyticsTask(
    override val taskId: Int,
    analyticsData: String
) : Command {
    override var status: TaskStatus = TaskStatus.Pending

    override suspend fun execute() {
        status = TaskStatus.Running
        println("Send Analytics Task Logic")
        status = TaskStatus.Completed
    }

    override fun cancel() {
        status = TaskStatus.Cancelled
    }

    override fun retry() {
        status = TaskStatus.Pending
    }
}