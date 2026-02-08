package com.ritesh.verdictai.data.local.history

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "case_table")
data class CaseEntity(
    @PrimaryKey val id: String,
    val name: String?,
    val solved: Boolean
)