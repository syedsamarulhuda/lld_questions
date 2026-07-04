package design_patterns.facade.checkout_facade

class CartService {

    private val productList = mutableListOf<CartItem>()

    suspend fun getItems(): List<CartItem> {
        return productList.apply {
            add(CartItem("p1001", 400.0, false))
            add(CartItem("p1003", 300.0, false))
            add(CartItem("p1033", 430.0, false))
        }
    }

    suspend fun getCartPrice(): Double {
        var totalPrice = 0.0

        for (cartItem in productList) {
            totalPrice += cartItem.price
        }

        return totalPrice

    }

    suspend fun clearCart() {
        productList.clear()
    }
}
