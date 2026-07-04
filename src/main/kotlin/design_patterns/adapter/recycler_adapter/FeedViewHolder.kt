package design_patterns.adapter.recycler_adapter

interface FeedViewHolder<T : FeedItem> {
    fun bind(item: T)
}