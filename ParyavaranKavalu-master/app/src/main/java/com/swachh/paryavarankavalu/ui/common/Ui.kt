package com.swachh.paryavarankavalu.ui.common

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.ColorInt
import androidx.core.view.setPadding
import com.google.android.material.card.MaterialCardView

fun Context.dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

fun TextView.styleText(sizeSp: Float, @ColorInt color: Int = Color.parseColor("#212121"), bold: Boolean = false) {
    textSize = sizeSp
    setTextColor(color)
    typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
}

fun Context.verticalLayout(
    paddingDp: Int = 0,
    gravityValue: Int = Gravity.NO_GRAVITY
): LinearLayout = LinearLayout(this).apply {
    orientation = LinearLayout.VERTICAL
    gravity = gravityValue
    setPadding(dp(paddingDp))
}

fun Context.card(cornerDp: Int = 12): MaterialCardView = MaterialCardView(this).apply {
    radius = dp(cornerDp).toFloat()
    cardElevation = dp(3).toFloat()
    setCardBackgroundColor(Color.WHITE)
    layoutParams = ViewGroup.MarginLayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}

fun View.withMargins(left: Int = 0, top: Int = 0, right: Int = 0, bottom: Int = 0): View {
    val params = layoutParams as? ViewGroup.MarginLayoutParams
        ?: ViewGroup.MarginLayoutParams(
            layoutParams ?: ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
    params.setMargins(left, top, right, bottom)
    layoutParams = params
    return this
}
