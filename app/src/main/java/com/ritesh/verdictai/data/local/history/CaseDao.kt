package com.ritesh.verdictai.data.local.history

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.ritesh.verdictai.model.Observation
import kotlinx.coroutines.flow.Flow

@Dao
interface CaseDao {
    // case
    @Upsert
    suspend fun saveCase(entity: CaseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatHistory(entity: ChatHistoryEntity)

    @Query("SELECT * FROM case_table")
    fun getAllCases(): Flow<List<CaseEntity>>

    @Query("SELECT * FROM case_table WHERE id =:id LIMIT 1")
    fun getCaseById(id: String): Flow<CaseEntity?>

    @Query("SELECT * FROM history_table WHERE caseId =:caseId ORDER BY timeStamp ASC")
    fun getChatHistory(caseId: String): Flow<List<ChatHistoryEntity>>

    // character
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(entity: CharacterEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestimony(entity: TestimonyEntity)

    @Query("SELECT * FROM character_table WHERE id =:id LIMIT 1")
    fun getCharacterById(id: String): Flow<CharacterEntity?>

    @Query("SELECT * FROM character_table WHERE caseId =:caseId" )
    fun getCharactersByCase(caseId: String): Flow<List<CharacterEntity>>

    @Query("SELECT * FROM testimony_table WHERE caseId =:caseId AND characterId =:characterId")
    fun getTestimonies(caseId: String, characterId: String): Flow<List<TestimonyEntity>>

    // clue
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClue(entity: ClueEntity)

    @Query("SELECT * FROM clue_table WHERE caseId =:caseId")
    fun getCluesByCase(caseId: String): Flow<List<ClueEntity>>

    // place
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlace(entity: PlaceEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertObservation(entity: ObservationEntity)

    @Query("SELECT * FROM place_table WHERE caseId =:caseId")
    fun getPlacesByCase(caseId: String): Flow<List<PlaceEntity>>

    @Query("SELECT * FROM observation_table WHERE caseId =:caseId AND placeId =:placeId")
    fun getObservations(caseId:String, placeId: String): Flow<List<Observation>>

}