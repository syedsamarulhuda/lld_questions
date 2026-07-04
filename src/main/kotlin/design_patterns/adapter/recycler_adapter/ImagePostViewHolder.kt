package design_patterns.adapter.recycler_adapter

class ImagePostViewHolder : FeedViewHolder<FeedItem.ImagePost> {
    override fun bind(item: FeedItem.ImagePost) {
        println("Image: ${item.imageUrl}")
    }
}