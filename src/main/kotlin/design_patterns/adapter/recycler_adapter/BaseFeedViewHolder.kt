package design_patterns.adapter.recycler_adapter

abstract class BaseFeedViewHolder<T : FeedItem>(
    private val view: Renderable
) : FeedViewHolder<T> {

    protected fun render(text: String) {
        view.render(text)
    }
}