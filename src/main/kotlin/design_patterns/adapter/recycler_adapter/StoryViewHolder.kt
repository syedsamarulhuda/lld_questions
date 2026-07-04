package design_patterns.adapter.recycler_adapter

class StoryViewHolder : FeedViewHolder<FeedItem.Story> {
    override fun bind(item: FeedItem.Story) {
        println("Text: ${item.username}")
        println("Like: ${item.avatarUrl}")
    }
}