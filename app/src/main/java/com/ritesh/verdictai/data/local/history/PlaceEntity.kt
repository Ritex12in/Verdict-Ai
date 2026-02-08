package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("place_table")
data class PlaceEntity(
    @PrimaryKey val id: String,
    val caseId: String,
    val name: String,
    val description: String
)
