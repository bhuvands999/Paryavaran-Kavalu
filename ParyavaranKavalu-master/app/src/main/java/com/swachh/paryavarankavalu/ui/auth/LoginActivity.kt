package com.swachh.paryavarankavalu.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.ui.common.card
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout
import com.swachh.paryavarankavalu.ui.main.MainActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = verticalLayout(24, Gravity.CENTER).apply {
            setBackgroundColor(getColor(R.color.surface))
        }
        val card = card(16).apply {
            layoutParams = ViewGroup.MarginLayoutParams(
                (resources.displayMetrics.widthPixels * 0.86f).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            addView(verticalLayout(20, Gravity.CENTER).apply {
                addView(ImageView(context).apply {
                    setImageResource(R.drawable.ic_leaf)
                    layoutParams = android.widget.LinearLayout.LayoutParams(dp(72), dp(72))
                })
                addView(TextView(context).apply {
                    text = "Welcome Back"
                    gravity = Gravity.CENTER
                    styleText(22f, getColor(R.color.text_primary), true)
                })
                addView(TextView(context).apply {
                    text = "Sign in to continue"
                    gravity = Gravity.CENTER
                    styleText(14f, getColor(R.color.text_secondary))
                })
                addView(MaterialButton(context).apply {
                    text = "Continue with Google"
                    icon = getDrawable(android.R.drawable.ic_dialog_email)
                    setTextColor(getColor(R.color.text_primary))
                    setBackgroundColor(android.graphics.Color.WHITE)
                    strokeColor = android.content.res.ColorStateList.valueOf(getColor(R.color.divider))
                    strokeWidth = dp(1)
                    layoutParams = android.widget.LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(56)
                    ).apply { topMargin = dp(28) }
                    setOnClickListener {
                        UserSession.isLoggedIn = true
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    }
                })
                addView(TextView(context).apply {
                    text = "By signing in, you agree to our Terms & Privacy Policy"
                    gravity = Gravity.CENTER
                    styleText(10f, getColor(R.color.text_secondary))
                })
            })
        }
        root.addView(card)
        setContentView(root)
    }
}
