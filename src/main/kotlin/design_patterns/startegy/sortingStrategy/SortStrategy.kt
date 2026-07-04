package design_patterns.startegy.sortingStrategy

interface SortStrategy {
    fun sort(products: List<Product>): List<Product>
}