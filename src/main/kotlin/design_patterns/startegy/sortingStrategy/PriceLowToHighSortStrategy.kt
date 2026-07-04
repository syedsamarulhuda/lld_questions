package design_patterns.startegy.sortingStrategy

class PriceLowToHighSortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedBy { it.price }
    }
}