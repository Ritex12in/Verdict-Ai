package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("observation_table")
data class ObservationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val caseId: String,
    val placeId: String,
    val content: String
)
