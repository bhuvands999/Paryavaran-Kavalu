package com.swachh.paryavarankavalu.ui.karma

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.data.repository.ReportRepository
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout

class EcoKarmaFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val points = ReportRepository.karmaFor(UserSession.userId)
        return requireContext().verticalLayout(24, Gravity.CENTER).apply {
            setBackgroundColor(requireContext().getColor(R.color.background))
            addView(TextView(context).apply {
                text = "Eco-Karma"
                gravity = Gravity.CENTER
                styleText(26f, requireContext().getColor(R.color.text_primary), true)
            })
            addView(TextView(context).apply {
                text = points.toString()
                gravity = Gravity.CENTER
                styleText(64f, requireContext().getColor(R.color.primary_green), true)
            })
            addView(TextView(context).apply {
                text = "points earned through reporting and cleanups"
                gravity = Gravity.CENTER
                styleText(14f, requireContext().getColor(R.color.text_secondary))
            })
            addView(TextView(context).apply {
                text = "Leaderboard\n1. Eco Volunteer\n2. Ward Crew\n3. Community Champion"
                gravity = Gravity.CENTER
                styleText(16f, requireContext().getColor(R.color.text_primary), true)
            })
        }
    }
}
