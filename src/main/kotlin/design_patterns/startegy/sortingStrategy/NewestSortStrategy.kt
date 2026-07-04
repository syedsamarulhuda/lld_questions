package design_patterns.startegy.sortingStrategy

class NewestSortStrategy : SortStrategy {

    override fun sort(products: List<Product>): List<Product> {
        return products.sortedByDescending { it.createdAt }
    }
}