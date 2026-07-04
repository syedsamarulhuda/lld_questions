package design_patterns.startegy.sortingStrategy

class PopularitySortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedByDescending { it.popularity }
    }
}