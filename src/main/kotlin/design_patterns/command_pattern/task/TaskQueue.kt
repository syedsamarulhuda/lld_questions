package design_patterns.command_pattern.task

import kotlinx.coroutines.*
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentLinkedQueue

class TaskQueue {

    private val queue = ConcurrentLinkedQueue<Command>()

    private val scope = CoroutineScope(
        SupervisorJob() + Dispatchers.IO
    )

    private val jobs = ConcurrentHashMap<Int, Job>()

    fun enqueue(task: Command) {
        task.status = TaskStatus.Pending
        queue.offer(task)
        println("Task ${task.taskId} enqueued")
    }

    fun processAll() {
        while (true) {
            val task = queue.poll() ?: break

            // Skip cancelled tasks
            if (task.status == TaskStatus.Cancelled) {
                println("Task ${task.taskId} skipped — cancelled")
                continue
            }

            val job = scope.launch {
                try {
                    println("Task ${task.taskId} starting")
                    task.execute()
                    println("Task ${task.taskId} completed")
                } catch (e: CancellationException) {
                    task.status = TaskStatus.Cancelled
                    println("Task ${task.taskId} was cancelled")
                } catch (e: Exception) {
                    task.status = TaskStatus.Failed(e.message ?: "Unknown error")
                    println("Task ${task.taskId} failed: ${e.message}")
                } finally {
                    jobs.remove(task.taskId)
                }
            }

            jobs[task.taskId] = job
        }
    }

    fun cancel(taskId: Int) {
        // Cancel running job
        jobs[taskId]?.cancel()
        jobs.remove(taskId)

        // Cancel queued task
        queue.firstOrNull { it.taskId == taskId }
            ?.let { it.status = TaskStatus.Cancelled }

        println("Task $taskId cancelled")
    }

    fun retry(taskId: Int) {
        val task = queue.firstOrNull { it.taskId == taskId }
        task?.let {
            it.retry()
            println("Task $taskId queued for retry")
        }
    }

    fun getStatus(taskId: Int): TaskStatus? {
        return queue.firstOrNull { it.taskId == taskId }?.status
    }

    fun printAllStatus() {
        println("── Queue Status ──────────────")
        queue.forEach {
            println("Task ${it.taskId}: ${it.status}")
        }
        println("─────────────────────────────")
    }
}