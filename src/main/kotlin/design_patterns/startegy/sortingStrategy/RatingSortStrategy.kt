package design_patterns.startegy.sortingStrategy

class RatingSortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedByDescending { it.rating }
    }
}