package com.ritesh.verdictai.repository

import com.ritesh.verdictai.data.local.history.CaseEntity
import com.ritesh.verdictai.data.local.history.CharacterEntity
import com.ritesh.verdictai.data.local.history.ChatHistoryEntity
import com.ritesh.verdictai.data.local.history.ClueEntity
import com.ritesh.verdictai.data.local.history.ObservationEntity
import com.ritesh.verdictai.data.local.history.PlaceEntity
import com.ritesh.verdictai.data.local.history.TestimonyEntity
import com.ritesh.verdictai.model.Observation
import kotlinx.coroutines.flow.Flow

interface CaseRepository {
    // case
    suspend fun saveCase(entity: CaseEntity)
    fun getAllCases(): Flow<List<CaseEntity>>
    fun getCaseById(id: String): Flow<CaseEntity?>
    suspend fun insertChatHistory(entity: ChatHistoryEntity)
    fun getChatHistory(caseId: String): Flow<List<ChatHistoryEntity>>

    // character
    suspend fun insertCharacter(entity: CharacterEntity)
    suspend fun insertTestimony(entity: TestimonyEntity)
    fun getCharacterById(id: String): Flow<CharacterEntity?>
    fun getCharactersByCase(caseId: String): Flow<List<CharacterEntity>>
    fun getTestimonies(caseId: String, characterId: String): Flow<List<TestimonyEntity>>

    // clue
    suspend fun insertClue(entity: ClueEntity)
    fun getCluesByCase(caseId: String): Flow<List<ClueEntity>>

    // place
    suspend fun insertPlace(entity: PlaceEntity)
    suspend fun insertObservation(entity: ObservationEntity)
    fun getPlacesByCase(caseId: String): Flow<List<PlaceEntity>>
    fun getObservations(caseId:String, placeId: String): Flow<List<Observation>>
}