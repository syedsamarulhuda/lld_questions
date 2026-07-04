package design_patterns.factory.payment

class NetBankingPaymentMode: PaymentMode {

    override val paymentType: String = "netbanking"

    override fun pay(request: PaymentRequest) {
        println("${request.amount} Paid Using NET Banking.")
    }

}