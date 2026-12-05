package com.codsoft.quotes

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.widget.LinearLayout

class FavoritesActivity : Activity() {
    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        list = page("Favorites", "The quotes you saved", button("Back", false) { finish() })
        render()
    }

    private fun render() {
        list.removeAllViews()
        val writer = card()
        val own = input("Write your own quote")
        writer.add(own, 0)
        writer.add(button("Add to favorites") {
            val text = own.text.toString().trim()
            if (text.isEmpty()) own.error = "Write something first"
            else { Favorites(this).add("\"$text\"\n— Me"); render() }
        })
        list.add(writer, 0)
        val saved = Favorites(this).all().sorted()
        if (saved.isEmpty()) list.add(label("No favorites yet.", 16f, MUTED))
        saved.forEach { quote ->
            val card = card()
            card.addView(label(quote, 18f).apply { typeface = Typeface.SERIF })
            card.add(button("Share") { share(quote) })
            card.add(button("Copy", false) { copy(quote) }, 8)
            card.add(button("Remove", false) { Favorites(this).toggle(quote); render() }, 8)
            list.add(card)
        }
    }
}
