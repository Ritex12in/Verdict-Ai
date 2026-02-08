package com.ritesh.verdictai.data.local.history

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [CaseEntity::class, CharacterEntity::class, ChatHistoryEntity::class,
        ClueEntity::class, ObservationEntity::class, PlaceEntity::class, TestimonyEntity::class
    ], version = 1, exportSchema = false
)
abstract class CaseDatabase: RoomDatabase() {

    abstract fun caseDao(): CaseDao

    companion object{

        @Volatile
        private var INSTANCE: CaseDatabase? = null

        fun getDatabase(context: Context): CaseDatabase{
            return INSTANCE?:synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CaseDatabase::class.java,
                    "case_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}