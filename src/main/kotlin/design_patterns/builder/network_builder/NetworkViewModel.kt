package design_patterns.builder.network_builder

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class NetworkViewModel {

    private val scope = CoroutineScope(Dispatchers.Default)
    // These will called from there respect DAO and will be accessed  via Repository
    fun networkBuilder() {
        scope.launch {

            val postRequest = NetworkRequest.Builder()
                .url("https://api.stage.test.com/users")
                .method(HttpMethod.POST)
                .header("Authorization", "Bearer token123")
                .header("Content-Type", "application/json")
                .body("""{"name": "Samar", "city": "Noida"}""")
                .timeout(60)
                .retryCount(3)
                .build()

            println(postRequest.toString())


            val getRequest = NetworkRequest.Builder()
                .url("https://api.stage.test.com/users")
                .method(HttpMethod.GET)
                .header("Authorization", "Bearer token123")
                .timeout(30)
                .build()

            println(getRequest.toString())


            val invalidRequest = NetworkRequest.Builder()
                .url("https://api.stage.test.com/users")
                .method(HttpMethod.GET)
                .body("invalid body")
                .build()

            println(invalidRequest.toString())
        }
    }

    fun clear() {
        scope.cancel()
    }
}