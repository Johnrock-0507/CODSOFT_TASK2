package com.codsoft.quotes

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast

class Favorites(context: Context) {
    private val prefs = context.getSharedPreferences("favorites", Context.MODE_PRIVATE)

    // getStringSet's result must be copied before it is modified.
    fun all(): Set<String> = HashSet(prefs.getStringSet("quotes", emptySet()) ?: emptySet())

    fun add(quote: String) {
        if (quote !in all()) toggle(quote)
    }

    fun toggle(quote: String) {
        val set = HashSet(all())
        if (!set.remove(quote)) set.add(quote)
        prefs.edit().putStringSet("quotes", set).apply()
    }
}

fun Context.copy(text: String) {
    getSystemService(ClipboardManager::class.java).setPrimaryClip(ClipData.newPlainText("Quote", text))
    Toast.makeText(this, "Quote copied", Toast.LENGTH_SHORT).show()
}

fun Context.share(text: String) {
    val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
    startActivity(Intent.createChooser(send, "Share quote"))
}
