package org.ecews.e2si.features.e2si_forms.domain.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "client")
data class Client(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lgaCode: String,
    val facilityCode: String,
    val uniqueId: String,
    val clientInitials: String?,
    val age: Int,
    val sex: String,
    val presentingComplaint: String?,
    val historyOfPresentingComplaint: String?,
    val relevantPhysicalExaminationFindings: String?,
    val relevantInvestigationFindings: String?,
    val relevantPastMedicalHistory: String?,
    val workingDiagnosis: String?,
    val areaOfSpecialty: String,
    val clientsAgreedDateOfVisit: LocalDate?,
    val requestedBy: String?,
    val archived: Int?
)