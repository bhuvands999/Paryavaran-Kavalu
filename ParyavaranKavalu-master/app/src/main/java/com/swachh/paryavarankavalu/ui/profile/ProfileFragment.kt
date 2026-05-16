package com.swachh.paryavarankavalu.ui.profile

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.common.verticalLayout

class ProfileFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View =
        requireContext().verticalLayout(20, Gravity.CENTER_HORIZONTAL).apply {
            setBackgroundColor(requireContext().getColor(R.color.background))
            addView(TextView(context).apply {
                text = UserSession.userName
                gravity = Gravity.CENTER
                styleText(24f, requireContext().getColor(R.color.text_primary), true)
            })
            addView(TextView(context).apply {
                text = "Local demo account\nFirebase Auth can be connected in UserSession and repository layers."
                gravity = Gravity.CENTER
                styleText(14f, requireContext().getColor(R.color.text_secondary))
            })
            addView(MaterialButton(context).apply {
                text = "Sign Out"
                layoutParams = android.widget.LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    requireContext().dp(56)
                )
                setOnClickListener {
                    UserSession.isLoggedIn = false
                    requireActivity().finish()
                }
            })
        }
}
