package design_patterns.adapter.recycler_adapter

class FeedAdapter(private val items: List<FeedItem>) {

    // Step 1 — determine view type by position
    fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is FeedItem.ImagePost -> FeedViewType.IMAGE_POST
            is FeedItem.TextPost -> FeedViewType.TEXT_POST
            is FeedItem.Ad -> FeedViewType.AD
            is FeedItem.Story -> FeedViewType.STORY
        }
    }

    // Step 2 — create correct ViewHolder by type
    fun onCreateViewHolder(viewType: Int): FeedViewHolder<*> {
        return when (viewType) {
            FeedViewType.IMAGE_POST -> ImagePostViewHolder()
            FeedViewType.TEXT_POST -> TextPostViewHolder()
            FeedViewType.AD -> AdViewHolder()
            FeedViewType.STORY -> StoryViewHolder()
            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    // Step 3 — bind — type-safe via sealed class when
    @Suppress("UNCHECKED_CAST")
    fun onBindViewHolder(holder: FeedViewHolder<*>, position: Int) {
        val item = items[position]
        when {
            holder is ImagePostViewHolder && item is FeedItem.ImagePost -> holder.bind(item)
            holder is TextPostViewHolder && item is FeedItem.TextPost -> holder.bind(item)
            holder is AdViewHolder && item is FeedItem.Ad -> holder.bind(item)
            holder is StoryViewHolder && item is FeedItem.Story -> holder.bind(item)
        }
    }

    // Simulate RecyclerView rendering
    fun render() {
        println("── Feed ────────────────────────")
        items.forEachIndexed { position, _ ->
            val viewType = getItemViewType(position)
            val holder = onCreateViewHolder(viewType)
            onBindViewHolder(holder, position)
            println()
        }
        println("── End of Feed ─────────────────")
    }
}