package com.codsoft.quotes

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

val ACCENT = Color.parseColor("#3B1E8F")
val ACCENT_LIGHT = Color.parseColor("#8B5CF6")
val PAGE = Color.parseColor("#F6F4FC")
val INK = Color.parseColor("#1F2933")
val MUTED = Color.parseColor("#64707D")
val LINE = Color.parseColor("#D9DEE4")

fun Context.dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()

fun Context.rounded(fill: Int, radius: Int = 16, stroke: Int? = null): GradientDrawable =
    GradientDrawable().apply {
        setColor(fill)
        cornerRadius = dp(radius).toFloat()
        if (stroke != null) setStroke(dp(1), stroke)
    }

fun Context.gradient(radius: Int = 0): GradientDrawable =
    GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(ACCENT, ACCENT_LIGHT))
        .apply { cornerRadius = dp(radius).toFloat() }

fun Context.column(padding: Int = 16): LinearLayout = LinearLayout(this).apply {
    orientation = LinearLayout.VERTICAL
    setPadding(dp(padding), dp(padding), dp(padding), dp(padding))
}

fun Context.card(): LinearLayout = column(16).apply {
    background = rounded(Color.WHITE)
    elevation = dp(2).toFloat()
}

fun Context.label(value: CharSequence, size: Float = 16f, color: Int = INK): TextView =
    TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        setPadding(0, dp(4), 0, dp(4))
    }

fun Context.button(value: String, primary: Boolean = true, onClick: (View) -> Unit): Button =
    Button(this).apply {
        text = value
        textSize = 16f
        isAllCaps = false
        typeface = Typeface.DEFAULT_BOLD
        stateListAnimator = null
        minHeight = dp(52)
        setPadding(dp(16), dp(8), dp(16), dp(8))
        setTextColor(if (primary) Color.WHITE else ACCENT)
        val shape = if (primary) rounded(ACCENT, 26) else rounded(Color.WHITE, 26, ACCENT_LIGHT)
        background = RippleDrawable(ColorStateList.valueOf(Color.argb(60, 128, 128, 128)), shape, null)
        setOnClickListener(onClick)
    }

fun Context.input(hintText: String, type: Int = InputType.TYPE_CLASS_TEXT): EditText =
    EditText(this).apply {
        hint = hintText
        inputType = type
        setTextColor(INK)
        setHintTextColor(MUTED)
        background = rounded(PAGE, 12, LINE)
        setPadding(dp(14), dp(14), dp(14), dp(14))
    }

fun LinearLayout.add(view: View, top: Int = 12) {
    addView(view, LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
    ).apply { topMargin = context.dp(top) })
}

/** Sets up a gradient header, a scrolling body and an optional pinned bottom view. Returns the body. */
fun Activity.page(heading: String, subtitle: String, bottom: View? = null): LinearLayout {
    val root = column(0).apply { setBackgroundColor(PAGE) }
    val header = column(24).apply { background = gradient() }
    header.addView(label(heading, 28f, Color.WHITE).apply { typeface = Typeface.DEFAULT_BOLD })
    header.addView(label(subtitle, 14f, Color.WHITE))
    root.addView(header)
    val body = column(16)
    root.addView(ScrollView(this).apply { addView(body) },
        LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
    if (bottom != null) {
        val bar = column(16).apply { gravity = Gravity.CENTER }
        bar.add(bottom, 0)
        root.addView(bar)
    }
    setContentView(root)
    return body
}
