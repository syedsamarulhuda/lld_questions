package design_patterns.abstract_factory.light_dark_theme.theme_observer

import java.lang.ref.WeakReference
import java.util.concurrent.CopyOnWriteArrayList

class ThemeManager {

    private val observers = CopyOnWriteArrayList<WeakReference<ThemeObserver>>()

    @Volatile
    private var isDarkMode = false

    fun register(observer: ThemeObserver) {
        observers.add(WeakReference(observer))
    }

    fun unregister(observer: ThemeObserver) {
        observers.remove(WeakReference(observer))
    }

    @Synchronized
    fun changeTheme(darkMode: Boolean) {
        isDarkMode = darkMode
        notifyObservers()
    }

    private fun notifyObservers() {
        observers.forEach {
            it.get()?.onThemeChanged(isDarkMode)
        }
    }
}