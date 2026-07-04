package design_patterns.startegy.sortingStrategy

object SortStrategyFactory {

    fun create(sortType: SortType): SortStrategy {
        return when (sortType) {
            SortType.PRICE_LOW_TO_HIGH -> PriceLowToHighSortStrategy()
            SortType.PRICE_HIGH_TO_LOW -> PriceHighToLowSortStrategy()
            SortType.RATING -> RatingSortStrategy()
            SortType.NEWEST -> NewestSortStrategy()
            SortType.POPULARITY -> PopularitySortStrategy()
            SortType.DISCOUNT -> DiscountSortStrategy()
        }
    }
}