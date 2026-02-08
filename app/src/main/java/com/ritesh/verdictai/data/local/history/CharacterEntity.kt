package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character_table")
data class CharacterEntity(
    @PrimaryKey val id: String,
    val caseId: String,
    val name: String,
    val role: String,
    val description: String
)
