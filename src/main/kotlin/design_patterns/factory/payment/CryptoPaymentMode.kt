package design_patterns.factory.payment

class CryptoPaymentMode : PaymentMode {
    override val paymentType: String = "crypto"

    override fun pay(request: PaymentRequest) {

        println("${request.amount} paid by Crypto.")
    }
}