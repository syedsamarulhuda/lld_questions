package design_patterns.singleton.thread_safe_network_client

class PaymentRepository {

    fun fetchPayments() {

        NetworkClient
            .getInstance()
            .makeRequest(
                "payments"
            )
    }
}