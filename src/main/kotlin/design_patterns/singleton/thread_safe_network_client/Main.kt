package design_patterns.singleton.thread_safe_network_client

fun main() {
    NetworkClient.initialize(
        baseUrl = "https://test.com",
        timeout = 30
    )

    val userRepository = UserRepository()
    userRepository.fetchUsers()

    val paymentRepository = PaymentRepository()
    paymentRepository.fetchPayments()

}