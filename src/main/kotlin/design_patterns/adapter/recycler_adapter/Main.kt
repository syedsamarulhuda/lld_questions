package design_patterns.adapter.recycler_adapter

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking


fun main() {
    val feed = listOf(
        FeedItem.Story("avatar.jpg", "samar_dev"),
        FeedItem.ImagePost("photo.jpg", "Beautiful sunset 🌅", 142),
        FeedItem.TextPost("Excited about my Adobe interview! 🚀", 89),
        FeedItem.Ad("ad_banner.jpg", "Try Adobe Creative Cloud"),
        FeedItem.ImagePost("food.jpg", "Lunch was amazing 🍜", 203),
        FeedItem.TextPost("Kotlin coroutines are awesome!", 67)
    )

    val adapter = FeedAdapter(feed)
    adapter.render()
}