package design_patterns.startegy.sortingStrategy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val products = listOf(
            Product(
                name = "Phone",
                price = 50000,
                rating = 4.5f,
                id = 1003,
                popularity = 85,
                discountPercentage = 10,
                createdAt = 1718000000000
            ),
            Product(
                name = "Laptop",
                price = 80000,
                rating = 4.8f,
                id = 1001,
                popularity = 95,
                discountPercentage = 15,
                createdAt = 1719000000000
            ),
            Product(
                name = "Watch",
                price = 10000,
                rating = 4.1f,
                id = 1005,
                popularity = 70,
                discountPercentage = 25,
                createdAt = 1717000000000
            )
        )


        val viewModel = ProductListSortingViewModel()
        viewModel.setSortType(SortType.PRICE_HIGH_TO_LOW)
        viewModel.sort(products) { priceSortedlist ->
            println("Price High to low Sorted List :- $priceSortedlist")
        }

        viewModel.setSortType(SortType.RATING)
        viewModel.sort(products) { ratingSortedlist ->
            println("Rating Sorted List :- $ratingSortedlist")
        }

        viewModel.setSortType(SortType.NEWEST)
        viewModel.sort(products) { newetSortedlist ->
            println("Newest Sorted List :- $newetSortedlist")
        }

        delay(1000)
        viewModel.clear()
    }

}