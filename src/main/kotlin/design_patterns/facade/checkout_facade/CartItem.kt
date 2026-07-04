package design_patterns.facade.checkout_facade

data class CartItem(
    val productId: String,
    val price: Double,
    val isOutOfStock:Boolean
)
