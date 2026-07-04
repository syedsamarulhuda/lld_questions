package design_patterns.singleton.thread_safe_network_client

class UserRepository {

    private val networkClient =
        NetworkClient.getInstance()

    fun fetchUsers() {

        networkClient.makeRequest(
            "users"
        )
    }
}