package com.codsoft.quotes

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainActivity : Activity() {
    private lateinit var favorites: Favorites
    private lateinit var quoteView: TextView
    private lateinit var authorView: TextView
    private lateinit var favoriteButton: Button
    private var index = 0
    private var day = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        favorites = Favorites(this)
        day = savedInstanceState?.getLong("day") ?: LocalDate.now().toEpochDay()
        index = savedInstanceState?.getInt("index") ?: quoteIndexFor(day)

        val date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM"))
        val body = page("Quote of the Day", date)

        val hero = column(28).apply {
            background = gradient(24)
            elevation = dp(6).toFloat()
            minimumHeight = dp(280)
            gravity = Gravity.CENTER
        }
        quoteView = label("", 26f, Color.WHITE).apply {
            gravity = Gravity.CENTER
            typeface = Typeface.create(Typeface.SERIF, Typeface.ITALIC)
        }
        authorView = label("", 16f, Color.WHITE).apply { gravity = Gravity.CENTER }
        hero.add(quoteView, 0)
        hero.add(authorView, 20)
        body.add(hero, 4)

        favoriteButton = button("") { favorites.toggle(current()); render() }
        body.add(favoriteButton, 24)
        body.add(button("Share this quote", false) { share(current()) })
        body.add(button("Copy text", false) { copy(current()) })
        val prefs = getSharedPreferences("look", MODE_PRIVATE)
        val themes = listOf("#3B1E8F" to "#8B5CF6", "#0F766E" to "#34D399", "#9D174D" to "#FB7185", "#0F172A" to "#3B82F6")
        fun applyTheme() {
            val (from, to) = themes[prefs.getInt("theme", 0) % themes.size]
            hero.background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.parseColor(from), Color.parseColor(to))).apply { cornerRadius = dp(24).toFloat() }
        }
        applyTheme()
        body.add(button("Change card colour", false) {
            prefs.edit().putInt("theme", (prefs.getInt("theme", 0) + 1) % themes.size).apply()
            applyTheme()
        })
        body.add(button("Another quote", false) { index = nextRandomIndex(index); render() })
        body.add(button("My favorites", false) { startActivity(Intent(this, FavoritesActivity::class.java)) })
    }

    override fun onResume() {
        super.onResume()
        val today = LocalDate.now().toEpochDay()
        if (today != day) { day = today; index = quoteIndexFor(today) }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("index", index)
        outState.putLong("day", day)
    }

    private fun current() = QUOTES[index].formatted()

    private fun render() {
        quoteView.alpha = 0f
        quoteView.animate().alpha(1f).setDuration(450).start()
        quoteView.text = "“${QUOTES[index].text}”"
        authorView.text = "— ${QUOTES[index].author}"
        favoriteButton.text = if (current() in favorites.all()) "★  Saved (tap to remove)" else "☆  Save to favorites"
    }
}
