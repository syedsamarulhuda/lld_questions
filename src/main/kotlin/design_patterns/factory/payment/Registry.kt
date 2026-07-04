package design_patterns.factory.payment

object Registry {

    fun registerPaymentModes() {
        PaymentModeFactory.register { UpiPaymentMode() }
        PaymentModeFactory.register { CreditCardPaymentMode() }
        PaymentModeFactory.register { NetBankingPaymentMode() }
        PaymentModeFactory.register { CryptoPaymentMode() }
        PaymentModeFactory.register { PayLaterPaymentMode() }
    }
}