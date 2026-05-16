package com.swachh.paryavarankavalu.ui.onboarding

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class OnboardingSlide(
    val icon: String,
    val title: String,
    val subtitle: String
) : Parcelable
