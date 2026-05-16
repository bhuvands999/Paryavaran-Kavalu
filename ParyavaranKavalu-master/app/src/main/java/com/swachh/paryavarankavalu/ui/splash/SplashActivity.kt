package com.swachh.paryavarankavalu.ui.splash

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.ui.auth.LoginActivity
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout
import com.swachh.paryavarankavalu.ui.main.MainActivity
import com.swachh.paryavarankavalu.ui.onboarding.OnboardingActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = verticalLayout(24, Gravity.CENTER).apply {
            setBackgroundResource(R.drawable.gradient_green)
        }
        val logo = ImageView(this).apply {
            setImageResource(R.drawable.ic_leaf)
            layoutParams = android.widget.LinearLayout.LayoutParams(dp(120), dp(120))
        }
        val title = TextView(this).apply {
            text = getString(R.string.app_name)
            styleText(24f, android.graphics.Color.WHITE, true)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Environment Guardian"
            styleText(14f, android.graphics.Color.WHITE)
            gravity = Gravity.CENTER
        }
        val progress = ProgressBar(this).apply {
            isIndeterminate = true
            layoutParams = android.widget.LinearLayout.LayoutParams(dp(44), dp(44)).apply {
                topMargin = dp(96)
            }
        }
        root.addView(logo)
        root.addView(title)
        root.addView(subtitle)
        root.addView(progress)
        setContentView(root)

        lifecycleScope.launch {
            delay(1200)
            val target = when {
                UserSession.isLoggedIn -> MainActivity::class.java
                else -> OnboardingActivity::class.java
            }
            startActivity(Intent(this@SplashActivity, target))
            finish()
        }
    }
}
