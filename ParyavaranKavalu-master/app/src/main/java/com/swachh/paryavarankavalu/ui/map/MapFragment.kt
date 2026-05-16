package com.swachh.paryavarankavalu.ui.map

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.swachh.paryavarankavalu.R
import com.swachh.paryavarankavalu.data.model.Report
import com.swachh.paryavarankavalu.data.model.ReportStatus
import com.swachh.paryavarankavalu.data.repository.ReportRepository
import com.swachh.paryavarankavalu.ui.common.dp
import com.swachh.paryavarankavalu.ui.common.styleText
import com.swachh.paryavarankavalu.ui.main.MainActivity

class MapFragment : Fragment(), OnMapReadyCallback {
    private var googleMap: GoogleMap? = null
    private var activeFilter = "All"
    private var mapContainerId: Int = View.NO_ID

    private val locationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) enableMyLocation()
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val context = requireContext()
        mapContainerId = View.generateViewId()

        return FrameLayout(context).apply {
            setBackgroundColor(context.getColor(R.color.surface))

            addView(FrameLayout(context).apply {
                id = mapContainerId
                layoutParams = FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            })

            addView(MaterialCardView(context).apply {
                radius = context.dp(8).toFloat()
                cardElevation = context.dp(4).toFloat()
                setCardBackgroundColor(android.graphics.Color.WHITE)
                layoutParams = FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP
                ).apply {
                    setMargins(context.dp(16), context.dp(16), context.dp(16), 0)
                }
                addView(LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(context.dp(12), context.dp(10), context.dp(12), context.dp(10))
                    addView(TextView(context).apply {
                        text = "Cleanliness Map"
                        styleText(18f, context.getColor(R.color.text_primary), true)
                    })
                    addView(HorizontalScrollView(context).apply {
                        isHorizontalScrollBarEnabled = false
                        addView(ChipGroup(context).apply {
                            isSingleSelection = true
                            isSingleLine = true
                            listOf("All", "Plastic Waste", "Bio-degradable", "E-waste", "Construction Debris")
                                .forEachIndexed { index, label ->
                                    addView(Chip(context).apply {
                                        text = label
                                        isCheckable = true
                                        isChecked = index == 0
                                        setOnClickListener {
                                            activeFilter = label
                                            renderMarkers(ReportRepository.observeReports().value.orEmpty())
                                        }
                                    })
                                }
                        })
                    })
                })
            })

            if (context.getString(R.string.google_maps_key) == "YOUR_GOOGLE_MAPS_API_KEY") {
                addView(MaterialCardView(context).apply {
                    radius = context.dp(8).toFloat()
                    setCardBackgroundColor(context.getColor(R.color.status_red))
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        Gravity.CENTER
                    ).apply {
                        setMargins(context.dp(24), 0, context.dp(24), 0)
                    }
                    addView(TextView(context).apply {
                        text = "Add a valid MAPS_API_KEY in local.properties to show map tiles."
                        gravity = Gravity.CENTER
                        setPadding(context.dp(14), context.dp(12), context.dp(14), context.dp(12))
                        styleText(14f, android.graphics.Color.WHITE, true)
                    })
                })
            }

            addView(MaterialButton(context).apply {
                icon = context.getDrawable(android.R.drawable.ic_menu_camera)
                text = "Report"
                layoutParams = FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    context.dp(56),
                    Gravity.BOTTOM or Gravity.END
                ).apply {
                    setMargins(0, 0, context.dp(16), context.dp(16))
                }
                setOnClickListener { (activity as? MainActivity)?.openReport() }
            })
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        if (childFragmentManager.findFragmentById(mapContainerId) == null) {
            childFragmentManager.beginTransaction()
                .replace(mapContainerId, SupportMapFragment.newInstance())
                .commitNow()
        }
        (childFragmentManager.findFragmentById(mapContainerId) as SupportMapFragment)
            .getMapAsync(this)
        ReportRepository.observeReports().observe(viewLifecycleOwner) { renderMarkers(it) }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map.apply {
            uiSettings.isZoomControlsEnabled = true
            uiSettings.isMyLocationButtonEnabled = true
            setOnMarkerClickListener { marker ->
                (marker.tag as? String)?.let { reportId ->
                    ReportDetailBottomSheet.newInstance(reportId)
                        .show(childFragmentManager, "report-detail")
                }
                true
            }
        }
        enableMyLocation()
        renderMarkers(ReportRepository.observeReports().value.orEmpty())
    }

    private fun enableMyLocation() {
        val context = context ?: return
        val map = googleMap ?: return
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            locationPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            return
        }
        map.isMyLocationEnabled = true
        LocationServices.getFusedLocationProviderClient(context).lastLocation
            .addOnSuccessListener { location ->
                val target = location?.let { LatLng(it.latitude, it.longitude) }
                    ?: LatLng(12.9716, 77.5946)
                map.animateCamera(CameraUpdateFactory.newLatLngZoom(target, 13f))
            }
    }

    private fun renderMarkers(reports: List<Report>) {
        val map = googleMap ?: return
        map.clear()
        val visibleReports = reports.filter { activeFilter == "All" || it.wasteType == activeFilter }
        visibleReports.forEach { report ->
            val hue = if (report.status == ReportStatus.Pending) {
                BitmapDescriptorFactory.HUE_RED
            } else {
                BitmapDescriptorFactory.HUE_GREEN
            }
            val marker = map.addMarker(
                MarkerOptions()
                    .position(LatLng(report.latitude, report.longitude))
                    .title(report.wasteType)
                    .snippet(report.status.name)
                    .icon(BitmapDescriptorFactory.defaultMarker(hue))
            )
            marker?.tag = report.id
        }
        if (visibleReports.isNotEmpty()) {
            val first = visibleReports.first()
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(first.latitude, first.longitude), 12f))
        }
    }
}
