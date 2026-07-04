package design_patterns.factory.payment

object PaymentModeFactory {

    private val paymentModes: MutableMap<String, () -> PaymentMode> = mutableMapOf()


    fun register(paymentMode: () -> PaymentMode) {
        val paymentModeType = paymentMode().paymentType
        paymentModes[paymentModeType] = paymentMode

    }

    fun getPaymentMode(paymentType: String): PaymentMode {
        return paymentModes[paymentType]?.invoke() ?: throw IllegalArgumentException("Invalid Payment Type")
    }
}