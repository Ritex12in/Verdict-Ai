package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("testimony_table")
data class TestimonyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val characterId: String,
    val caseId: String,
    val content: String
)
