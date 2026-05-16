package com.swachh.paryavarankavalu.ui.main

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.ui.common.NavIds
import com.swachh.paryavarankavalu.ui.karma.EcoKarmaFragment
import com.swachh.paryavarankavalu.ui.map.MapFragment
import com.swachh.paryavarankavalu.ui.myreports.MyReportsFragment
import com.swachh.paryavarankavalu.ui.profile.ProfileFragment
import com.swachh.paryavarankavalu.ui.report.ReportFragment

class MainActivity : AppCompatActivity() {
    private val containerId = View.generateViewId()
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(getColor(R.color.background))
        }
        val container = FrameLayout(this).apply {
            id = containerId
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        }
        bottomNav = BottomNavigationView(this).apply {
            menu.add(0, NavIds.HOME, 0, "Home").setIcon(android.R.drawable.ic_dialog_map)
            menu.add(0, NavIds.REPORT, 1, "Report").setIcon(android.R.drawable.ic_menu_camera)
            menu.add(0, NavIds.MY_REPORTS, 2, "My Reports").setIcon(android.R.drawable.ic_menu_agenda)
            menu.add(0, NavIds.KARMA, 3, "Eco-Karma").setIcon(android.R.drawable.star_big_on)
            menu.add(0, NavIds.PROFILE, 4, "Profile").setIcon(android.R.drawable.ic_menu_myplaces)
            itemIconTintList = android.content.res.ColorStateList.valueOf(getColor(R.color.primary_green))
            itemTextColor = android.content.res.ColorStateList.valueOf(getColor(R.color.primary_green))
            setOnItemSelectedListener { item ->
                loadFragment(
                    when (item.itemId) {
                        NavIds.REPORT -> ReportFragment()
                        NavIds.MY_REPORTS -> MyReportsFragment()
                        NavIds.KARMA -> EcoKarmaFragment()
                        NavIds.PROFILE -> ProfileFragment()
                        else -> MapFragment()
                    }
                )
                true
            }
        }
        root.addView(container)
        root.addView(bottomNav)
        setContentView(root)
        if (savedInstanceState == null) {
            bottomNav.selectedItemId = NavIds.HOME
        }
    }

    fun openReport() {
        bottomNav.selectedItemId = NavIds.REPORT
    }

    fun openHome() {
        bottomNav.selectedItemId = NavIds.HOME
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(containerId, fragment)
            .commit()
    }
}
