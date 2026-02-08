package com.ritesh.verdictai.data.repository

import com.ritesh.verdictai.data.local.history.CaseDao
import com.ritesh.verdictai.data.local.history.CaseEntity
import com.ritesh.verdictai.data.local.history.CharacterEntity
import com.ritesh.verdictai.data.local.history.ChatHistoryEntity
import com.ritesh.verdictai.data.local.history.ClueEntity
import com.ritesh.verdictai.data.local.history.ObservationEntity
import com.ritesh.verdictai.data.local.history.PlaceEntity
import com.ritesh.verdictai.data.local.history.TestimonyEntity
import com.ritesh.verdictai.model.Observation
import com.ritesh.verdictai.repository.CaseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CaseRepositoryImp @Inject constructor(private val dao: CaseDao): CaseRepository {
    override suspend fun saveCase(entity: CaseEntity) {
        dao.saveCase(entity)
    }

    override fun getAllCases(): Flow<List<CaseEntity>> {
        return dao.getAllCases()
    }

    override fun getCaseById(id: String): Flow<CaseEntity?> {
        return dao.getCaseById(id)
    }

    override suspend fun insertChatHistory(entity: ChatHistoryEntity) {
        dao.insertChatHistory(entity)
    }

    override fun getChatHistory(caseId: String): Flow<List<ChatHistoryEntity>> {
        return dao.getChatHistory(caseId)
    }

    override suspend fun insertCharacter(entity: CharacterEntity) {
        dao.insertCharacter(entity)
    }

    override suspend fun insertTestimony(entity: TestimonyEntity) {
        dao.insertTestimony(entity)
    }

    override fun getCharacterById(id: String): Flow<CharacterEntity?> {
        return dao.getCharacterById(id)
    }

    override fun getCharactersByCase(caseId: String): Flow<List<CharacterEntity>> {
        return dao.getCharactersByCase(caseId)
    }

    override fun getTestimonies(
        caseId: String,
        characterId: String
    ): Flow<List<TestimonyEntity>> {
        return dao.getTestimonies(caseId, characterId)
    }

    override suspend fun insertClue(entity: ClueEntity) {
        dao.insertClue(entity)
    }

    override fun getCluesByCase(caseId: String): Flow<List<ClueEntity>> {
        return dao.getCluesByCase(caseId)
    }

    override suspend fun insertPlace(entity: PlaceEntity) {
        dao.insertPlace(entity)
    }

    override suspend fun insertObservation(entity: ObservationEntity) {
        dao.insertObservation(entity)
    }

    override fun getPlacesByCase(caseId: String): Flow<List<PlaceEntity>> {
        return dao.getPlacesByCase(caseId)
    }

    override fun getObservations(
        caseId: String,
        placeId: String
    ): Flow<List<Observation>> {
        return dao.getObservations(caseId, placeId)
    }
}