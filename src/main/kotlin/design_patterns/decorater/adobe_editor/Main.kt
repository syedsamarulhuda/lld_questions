package design_patterns.decorater.adobe_editor

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

/**
 * Adobe — ExportHandler Factory
 *
Design a logging + auth + retry system for network requests using Decorator,
where each behavior (logging, auth token injection, retry logic, caching) is a
separate decorator that can be stacked in any combination.
 **/

fun main() {
    runBlocking {
        val viewModel = EditorViewModel()
        viewModel.format("hello claude")

        delay(1000)
        viewModel.clear()
    }
}