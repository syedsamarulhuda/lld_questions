package design_patterns.factory.payment

object PaymentModeTestFactory {


    fun getPaymentMode(type: String): PaymentMode? {

        return when (type) {
            "UPI" -> UpiPaymentMode()
            "CREDIT_CARD" -> CreditCardPaymentMode()
            "NETBANKING" -> NetBankingPaymentMode()

            else -> {
                null
            }
        }
    }
}