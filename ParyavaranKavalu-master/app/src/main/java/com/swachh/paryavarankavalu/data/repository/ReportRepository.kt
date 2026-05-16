package com.swachh.paryavarankavalu.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.swachh.paryavarankavalu.data.UserSession
import com.swachh.paryavarankavalu.data.model.Report
import com.swachh.paryavarankavalu.data.model.ReportStatus

object ReportRepository {
    private val reportsLiveData = MutableLiveData<List<Report>>()
    private val reports = mutableListOf(
        Report(
            userId = "resident-1",
            userName = "Ananya Rao",
            latitude = 12.9716,
            longitude = 77.5946,
            wasteType = "Plastic Waste",
            notes = "Bottles and packaging near the bus stop."
        ),
        Report(
            userId = "resident-2",
            userName = "Kiran Shetty",
            latitude = 12.9352,
            longitude = 77.6245,
            wasteType = "Bio-degradable",
            notes = "Vegetable market waste after closing hours.",
            status = ReportStatus.Cleaned,
            cleanedBy = "Ward Crew",
            cleanedAt = System.currentTimeMillis() - 86_400_000
        ),
        Report(
            userId = "resident-3",
            userName = "Meera Iyer",
            latitude = 12.9981,
            longitude = 77.5530,
            wasteType = "E-waste",
            notes = "Old wires and damaged electronics."
        )
    )

    init {
        publish()
    }

    fun observeReports(): LiveData<List<Report>> = reportsLiveData

    fun getReport(reportId: String): Report? = reports.firstOrNull { it.id == reportId }

    fun addReport(
        wasteType: String,
        notes: String,
        latitude: Double,
        longitude: Double,
        photoUrl: String = ""
    ) {
        reports.add(
            0,
            Report(
                userId = UserSession.userId,
                userName = UserSession.userName,
                photoUrl = photoUrl,
                latitude = latitude,
                longitude = longitude,
                wasteType = wasteType,
                notes = notes
            )
        )
        publish()
    }

    fun markCleaned(reportId: String, cleanerName: String = UserSession.userName) {
        val index = reports.indexOfFirst { it.id == reportId }
        if (index == -1) return
        reports[index] = reports[index].copy(
            status = ReportStatus.Cleaned,
            cleanedBy = cleanerName,
            cleanedAt = System.currentTimeMillis()
        )
        publish()
    }

    fun karmaFor(userId: String): Int =
        reports.filter { it.userId == userId || it.cleanedBy == UserSession.userName }
            .sumOf { if (it.status == ReportStatus.Cleaned) it.ecoKarmaPoints else 5 }

    fun userReports(userId: String): List<Report> = reports.filter { it.userId == userId }

    private fun publish() {
        reportsLiveData.value = reports.toList()
    }
}
