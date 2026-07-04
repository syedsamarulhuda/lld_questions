package design_patterns.facade.checkout_facade

class CheckoutService {

    fun checkout(cartItems: List<CartItem>, totalAMount: Double): String {
        return placeOrder(cartItems, totalAMount)
    }

    private fun placeOrder(
        cartItems: List<CartItem>,
        totalAmount: Double
    ): String {
        // Mock order creation
        return "ORD-${System.currentTimeMillis()}"
    }
}