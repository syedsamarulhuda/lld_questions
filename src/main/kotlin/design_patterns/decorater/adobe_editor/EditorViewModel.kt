package design_patterns.decorater.adobe_editor

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class EditorViewModel {

    private val scope = CoroutineScope(Dispatchers.Default)

    fun format(str: String) {
        scope.launch {
            val formatStr = TextFormatterBuilder(str).bold().italic().color("#000").build().format()
            println("Formated String : $formatStr")
        }
    }

    fun clear() {
        scope.cancel()
    }
}