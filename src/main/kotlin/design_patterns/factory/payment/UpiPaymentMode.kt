package design_patterns.factory.payment

class UpiPaymentMode : PaymentMode {

    override val paymentType: String = "upi"

    override fun pay(request: PaymentRequest) {
        println("${request.amount} Paid Using UPI.")
    }

}