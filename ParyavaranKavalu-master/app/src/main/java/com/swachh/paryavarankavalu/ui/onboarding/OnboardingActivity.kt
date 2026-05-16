package com.swachh.paryavarankavalu.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.button.MaterialButton
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.ui.auth.LoginActivity
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText

class OnboardingActivity : AppCompatActivity() {
    private val slides = listOf(
        OnboardingSlide("CAMERA", "Report Waste Blackspots", "Snap a photo and auto-tag the location."),
        OnboardingSlide("MAP", "Track Community Cleanliness", "See real-time status of reported sites."),
        OnboardingSlide("KARMA", "Earn Eco-Karma Points", "Get rewarded for making India cleaner.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20))
            setBackgroundColor(android.graphics.Color.WHITE)
        }
        val skip = TextView(this).apply {
            text = "Skip"
            gravity = Gravity.END
            styleText(14f, getColor(R.color.primary_green), true)
            setOnClickListener { openLogin() }
        }
        val pager = ViewPager2(this).apply {
            adapter = object : FragmentStateAdapter(this@OnboardingActivity) {
                override fun getItemCount() = slides.size
                override fun createFragment(position: Int) = OnboardingSlideFragment.newInstance(slides[position])
            }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        }
        val button = MaterialButton(this).apply {
            text = "Get Started"
            visibility = View.GONE
            setOnClickListener { openLogin() }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(56)
            )
        }
        pager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                skip.visibility = if (position == slides.lastIndex) View.INVISIBLE else View.VISIBLE
                button.visibility = if (position == slides.lastIndex) View.VISIBLE else View.GONE
            }
        })
        root.addView(skip)
        root.addView(pager)
        root.addView(button)
        setContentView(root)
    }

    private fun openLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
