package com.codsoft.quotes

data class Quote(val text: String, val author: String) {
    fun formatted() = "\"$text\"\n— $author"
}

val QUOTES = listOf(
    Quote("The journey of a thousand miles begins with a single step.", "Lao Tzu"),
    Quote("Well begun is half done.", "Proverb"),
    Quote("Fortune favours the bold.", "Latin proverb"),
    Quote("Knowledge is power.", "Francis Bacon"),
    Quote("Nothing great was ever achieved without enthusiasm.", "Ralph Waldo Emerson"),
    Quote("Little strokes fell great oaks.", "Benjamin Franklin"),
    Quote("Energy and persistence conquer all things.", "Benjamin Franklin"),
    Quote("To thine own self be true.", "William Shakespeare"),
    Quote("No act of kindness, no matter how small, is ever wasted.", "Aesop"),
    Quote("Practice makes perfect.", "Proverb"),
    Quote("Where there is a will, there is a way.", "Proverb"),
    Quote("Fall seven times, stand up eight.", "Japanese proverb"),
    Quote("Rome was not built in a day.", "Proverb"),
    Quote("Actions speak louder than words.", "Proverb"),
    Quote("Small progress today is still progress.", "Daily message"),
    Quote("Ask the question. Someone else is wondering too.", "Daily message"),
)

/** Same quote all day, next one tomorrow. */
fun quoteIndexFor(epochDay: Long, size: Int = QUOTES.size): Int = Math.floorMod(epochDay, size.toLong()).toInt()

/** A random index that differs from the current one. */
fun nextRandomIndex(current: Int, size: Int = QUOTES.size): Int =
    (current + (1 until size).random()) % size
