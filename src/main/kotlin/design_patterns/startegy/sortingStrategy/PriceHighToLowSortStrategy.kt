package design_patterns.startegy.sortingStrategy

class PriceHighToLowSortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedByDescending { it.price }
    }
}