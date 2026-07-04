package design_patterns.startegy.sortingStrategy

class DiscountSortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedByDescending { it.discountPercentage }
    }
}