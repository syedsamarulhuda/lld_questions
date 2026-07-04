package design_patterns.adapter.recycler_adapter

class TextPostViewHolder : FeedViewHolder<FeedItem.TextPost> {
    override fun bind(item: FeedItem.TextPost) {
        println("Text: ${item.content}")
        println("Like: ${item.likes}")
    }
}