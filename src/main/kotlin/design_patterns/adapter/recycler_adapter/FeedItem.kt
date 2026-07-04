package design_patterns.adapter.recycler_adapter

sealed class FeedItem {
    data class ImagePost(val imageUrl: String, val caption: String, val likes: Int) : FeedItem()
    data class TextPost(val content: String, val likes: Int) : FeedItem()
    data class Ad(val sponsoredImageUrl: String, val ctaText: String) : FeedItem()
    data class Story(val avatarUrl: String, val username: String) : FeedItem()
}