package com.swachh.paryavarankavalu.ui.myreports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.data.repository.ReportRepository
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout

class MyReportsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val root = requireContext().verticalLayout(16).apply {
            setBackgroundColor(requireContext().getColor(R.color.background))
        }
        root.addView(TextView(requireContext()).apply {
            text = "My Reports"
            styleText(24f, requireContext().getColor(R.color.text_primary), true)
        })
        val reports = ReportRepository.userReports(UserSession.userId)
        if (reports.isEmpty()) {
            root.addView(TextView(requireContext()).apply {
                text = "Your submitted reports will appear here."
                styleText(14f, requireContext().getColor(R.color.text_secondary))
            })
        } else {
            reports.forEach {
                val padding = requireContext().dp(12)
                root.addView(TextView(requireContext()).apply {
                    text = "${it.wasteType}\n${it.status.name} - Lat ${"%.4f".format(it.latitude)}, Lng ${"%.4f".format(it.longitude)}"
                    setPadding(padding, padding, padding, padding)
                    styleText(15f, requireContext().getColor(R.color.text_primary), true)
                    layoutParams = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                })
            }
        }
        return root
    }
}