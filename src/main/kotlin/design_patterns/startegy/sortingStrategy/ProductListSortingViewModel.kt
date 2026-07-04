package design_patterns.startegy.sortingStrategy

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class ProductListSortingViewModel() {

    private val scope = CoroutineScope(Dispatchers.Default)

    private var strategy: SortStrategy? = null

    fun setSortType(sortType: SortType) {
        strategy = SortStrategyFactory.create(sortType)
    }

    fun sort(products: List<Product>, onResult: (List<Product>) -> Unit) {
        scope.launch {
            strategy?.let {
                onResult.invoke(it.sort(products))
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}