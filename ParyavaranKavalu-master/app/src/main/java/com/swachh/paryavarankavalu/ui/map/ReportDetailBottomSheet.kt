package com.swachh.paryavarankavalu.ui.map

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.data.model.ReportStatus
import com.swachh.paryavarankavalu.data.repository.ReportRepository
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReportDetailBottomSheet : BottomSheetDialogFragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val report = ReportRepository.getReport(requireArguments().getString(ARG_ID).orEmpty())
            ?: error("Missing report")
        return requireContext().verticalLayout(16).apply {
            addView(TextView(context).apply {
                text = report.status.name.uppercase()
                styleText(12f, requireContext().getColor(if (report.status == ReportStatus.Pending) R.color.status_red else R.color.status_green), true)
            })
            addView(TextView(context).apply {
                text = report.wasteType
                styleText(22f, requireContext().getColor(R.color.text_primary), true)
            })
            addView(TextView(context).apply {
                text = "Reported by ${report.userName} on ${format(report.timestamp)}"
                styleText(13f, requireContext().getColor(R.color.text_secondary))
            })
            addView(Chip(context).apply { text = report.wasteType })
            addView(TextView(context).apply {
                text = "Lat: ${report.latitude}, Lng: ${report.longitude}"
                styleText(14f, requireContext().getColor(R.color.text_secondary))
            })
            if (report.notes.isNotBlank()) {
                addView(TextView(context).apply {
                    text = "Additional Notes\n${report.notes}"
                    styleText(14f, requireContext().getColor(R.color.text_primary))
                })
            }
            if (report.status == ReportStatus.Pending && report.userId != UserSession.userId) {
                addView(MaterialButton(context).apply {
                    text = "Mark as Cleaned"
                    layoutParams = android.widget.LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        requireContext().dp(56)
                    )
                    setOnClickListener {
                        ReportRepository.markCleaned(report.id)
                        Toast.makeText(context, "Marked as cleaned! +10 Eco-Karma", Toast.LENGTH_SHORT).show()
                        dismiss()
                    }
                })
            } else if (report.status == ReportStatus.Cleaned) {
                addView(TextView(context).apply {
                    text = "Cleaned by ${report.cleanedBy ?: "Community"} on ${format(report.cleanedAt ?: report.timestamp)}"
                    styleText(14f, requireContext().getColor(R.color.status_green), true)
                })
            }
        }
    }

    private fun format(timestamp: Long): String =
        SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(timestamp))

    companion object {
        private const val ARG_ID = "reportId"
        fun newInstance(reportId: String) = ReportDetailBottomSheet().apply {
            arguments = Bundle().apply { putString(ARG_ID, reportId) }
        }
    }
}
