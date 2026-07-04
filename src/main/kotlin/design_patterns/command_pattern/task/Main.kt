package design_patterns.command_pattern.task

fun main() {
    val taskQueue = TaskQueue()

    // Enqueue tasks
    taskQueue.enqueue(UploadFileTask(123, "user/test/file.jpg"))
    taskQueue.enqueue(SyncDataTask(456, "{data:[123,321]}"))
    taskQueue.enqueue(SendAnalyticsTask(789, "{test:data,id:123}"))

    // Cancel before processing
    taskQueue.cancel(456)

    // Check status
    taskQueue.printAllStatus()

    // Process all
    taskQueue.processAll()

    Thread.sleep(2000)

    // Retry a failed task
    val retryTask = UploadFileTask(999, "retry/file.jpg")
    retryTask.retry()
    taskQueue.enqueue(retryTask)
    taskQueue.processAll()

    Thread.sleep(3000)
}