package design_patterns.adapter.payment_gateway

import java.util.concurrent.ConcurrentHashMap

object PaymentProcessorFactory {

    private val paymentGateWays = ConcurrentHashMap<PaymentGatewayType, () -> PaymentProcessor>()

    fun register(paymentProcessor: () -> PaymentProcessor) {
        val gateWayType = paymentProcessor().gateWayType
        paymentGateWays[gateWayType] = paymentProcessor

    }

    fun getPaymentMode(paymentType: PaymentGatewayType): PaymentProcessor {
        return paymentGateWays[paymentType]?.invoke() ?: throw IllegalArgumentException("Invalid Payment Gate Way")
    }


}