package design_patterns.factory.payment

class ValidationExecutor(
    private val validators: List<PaymentValidator>
) {

    fun validate(request: PaymentRequest): Boolean {
        return validators.all {
            it.isValid(request)
        }
    }
}