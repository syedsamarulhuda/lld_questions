package design_patterns.adapter.recycler_adapter

class AdViewHolder : FeedViewHolder<FeedItem.Ad> {
    override fun bind(item: FeedItem.Ad) {
        println("Text: ${item.ctaText}")
        println("Like: ${item.sponsoredImageUrl}")
    }
}