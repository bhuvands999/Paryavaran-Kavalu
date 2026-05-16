package com.swachh.paryavarankavalu.ui.onboarding

import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout

class OnboardingSlideFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val slide = if (Build.VERSION.SDK_INT >= 33) {
            requireArguments().getParcelable(ARG_SLIDE, OnboardingSlide::class.java)
        } else {
            @Suppress("DEPRECATION")
            requireArguments().getParcelable(ARG_SLIDE)
        } ?: error("Missing onboarding slide")

        return requireContext().verticalLayout(16, Gravity.CENTER).apply {
            addView(TextView(context).apply {
                text = slide.icon
                textSize = 72f
                gravity = Gravity.CENTER
            })
            addView(TextView(context).apply {
                text = slide.title
                gravity = Gravity.CENTER
                styleText(22f, requireContext().getColor(R.color.text_primary), true)
            })
            addView(TextView(context).apply {
                text = slide.subtitle
                gravity = Gravity.CENTER
                styleText(15f, requireContext().getColor(R.color.text_secondary))
            })
        }
    }

    companion object {
        private const val ARG_SLIDE = "slide"
        fun newInstance(slide: OnboardingSlide) = OnboardingSlideFragment().apply {
            arguments = Bundle().apply { putParcelable(ARG_SLIDE, slide) }
        }
    }
}
