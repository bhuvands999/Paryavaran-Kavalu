package com.swachh.paryavarankavalu.data.model

import java.util.UUID

data class Report(
    val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val userName: String,
    val userPhoto: String = "",
    val photoUrl: String = "",
    val latitude: Double,
    val longitude: Double,
    val wasteType: String,
    val notes: String = "",
    val status: ReportStatus = ReportStatus.Pending,
    val timestamp: Long = System.currentTimeMillis(),
    val cleanedBy: String? = null,
    val cleanedAt: Long? = null,
    val ecoKarmaPoints: Int = 10
)

enum class ReportStatus {
    Pending,
    Cleaned
}
