package design_patterns.factory.payment

object ValidatorFactory {

    private val validators =
        mutableMapOf<String, List<PaymentValidator>>()

    fun register(
        type: String,
        validatorList: List<PaymentValidator>
    ) {
        validators[type] = validatorList
    }

    fun getValidators(
        type: String
    ): List<PaymentValidator> {

        return validators[type]
            ?: emptyList()
    }
}
