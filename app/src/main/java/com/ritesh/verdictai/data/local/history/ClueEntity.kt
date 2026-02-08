package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("clue_table")
data class ClueEntity(
    @PrimaryKey val id: String,
    val caseId: String,
    val title: String,
    val description: String
)
