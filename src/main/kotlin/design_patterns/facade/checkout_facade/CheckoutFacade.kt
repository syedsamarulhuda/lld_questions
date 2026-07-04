package design_patterns.facade.checkout_facade

import kotlinx.coroutines.delay

class CheckoutFacade(
    private val cartService: CartService,
    private val inventoryService: InventoryService,
    private val paymentService: PaymentService,
    private val notificationService: NotificationService,
    private val checkoutService: CheckoutService,
    private val analyticsService: AnalyticsService
) {

    suspend fun checkout() {

        val cartItems = cartService.getItems()
        val checkoutResult = inventoryService.checkAvailability(cartItems)

        when (checkoutResult) {
            is CheckoutResult.Success -> {
                inventoryService.reserveItems(cartItems)
            }

            is CheckoutResult.OutOfStock -> {
                println(checkoutResult.message)
                return
            }
        }

        val totalPrice = cartService.getCartPrice()
        val paymentResult = paymentService.charge(totalPrice)
         delay(2000)//mock payment service
        when (paymentResult) {
            is PaymentResult.Success -> {
                println("Success: ${paymentResult.message}")
                val orderId = checkoutService.checkout(cartItems, totalPrice)
                notificationService.sendOrderConfirmation(orderId)
                cartService.clearCart()
                analyticsService.trackPurchase(orderId, totalPrice)
            }

            is PaymentResult.Error -> {
                println("Error: ${paymentResult.message}")
                inventoryService.releaseReservation()
                notificationService.sendPaymentFailure()
                paymentService.refund(totalPrice)
            }
        }

    }
}