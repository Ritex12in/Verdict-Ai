package com.ritesh.verdictai.ui.presentation.screen.log

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.gson.Gson
import com.ritesh.verdictai.data.local.history.CharacterEntity
import com.ritesh.verdictai.data.local.history.ChatHistoryEntity
import com.ritesh.verdictai.data.local.history.ClueEntity
import com.ritesh.verdictai.data.local.history.ObservationEntity
import com.ritesh.verdictai.data.local.history.PlaceEntity
import com.ritesh.verdictai.data.local.history.TestimonyEntity
import com.ritesh.verdictai.model.AssistantResponse
import com.ritesh.verdictai.repository.CaseRepository
import com.ritesh.verdictai.utils.Prompt
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: CaseRepository
): ViewModel(){
    val chatHistory = mutableListOf<Content>()
    private val _chat = MutableStateFlow(emptyList<Message>())
    val chat: StateFlow<List<Message>> get() = _chat

    private val _typing = MutableStateFlow(false)
    val typing: StateFlow<Boolean> get() = _typing

    private val _nextActions = MutableStateFlow(emptyList<String>())
    val nextActions: StateFlow<List<String>> get() = _nextActions

    private val caseId = "123456789"

    private val model = Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
        modelName = "gemini-2.5-flash",
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = Prompt.getJsonSchema()
        })

    init {
        loadInitialData()
    }
    fun getResponse(prompt: String){
        _chat.value = _chat.value.plus(Message(MessageType.PLAYER, prompt))
        val chat = model.startChat(chatHistory)
        _typing.value = true
        viewModelScope.launch {
            try {
                val response = chat.sendMessage(prompt)
                val plainText = response.text?:"Error"
                val data = Gson().fromJson(plainText, AssistantResponse::class.java)
                saveData(plainText, prompt, data)
                _typing.value = false
            } catch (_: Exception) {
                _chat.value.plus(Message(MessageType.ASSISTANT,"Error"))
                _typing.value = false
            }
        }
    }

    fun startCase(){
        _typing.value = true
        viewModelScope.launch {
            try {
                val chat = model.startChat(chatHistory)
                val response = chat.sendMessage(Prompt.getPrompt())
                val plainText = response.text?:"Error"
                val data = Gson().fromJson(plainText, AssistantResponse::class.java)
                saveData(plainText,Prompt.getPrompt(), data)
                _typing.value = false
            } catch (_: Exception) {
                _chat.value.plus(Message(MessageType.ASSISTANT,"Error"))
                _typing.value = false
            }
        }
    }

    private fun loadInitialData(){
        viewModelScope.launch {
            val previousChat = repository.getChatHistory(caseId).first()
            previousChat.forEachIndexed { idx, chat->
                chatHistory.add(content(role = "user"){text(chat.user)})
                chatHistory.add(content(role = "model"){text(chat.model)})
                if (idx==0){
                    _chat.value = _chat.value.plus(Message(MessageType.ASSISTANT, chat.message))
                }
                else{
                    _chat.value = _chat.value.plus(Message(MessageType.PLAYER, chat.user))
                    _chat.value = _chat.value.plus(Message(MessageType.ASSISTANT, chat.message))
                }
            }
        }
    }

    private fun saveData(model:String, user:String, data: AssistantResponse){
        _chat.value = _chat.value.plus(Message(MessageType.ASSISTANT, data.message))
        _nextActions.value = data.outcome.nextActions
        chatHistory.add(content(role = "user"){text(user)})
        chatHistory.add(content(role = "model"){text(model)})
        viewModelScope.launch {
            data.outcome.newCharacters.forEach { char->
                val newChar = CharacterEntity(
                    id = char.id,
                    caseId = caseId,
                    name = char.name,
                    role = char.role,
                    description = char.description
                )
                repository.insertCharacter(newChar)
            }
            data.outcome.newClues.forEach { clue ->
                val newClue = ClueEntity(
                    id = clue.id,
                    caseId = caseId,
                    title = clue.title,
                    description = clue.description
                )
                repository.insertClue(newClue)
            }
            data.outcome.observations.forEach { observation ->
                val newObservation = ObservationEntity(
                    caseId = caseId,
                    placeId = observation.placeId,
                    content = observation.content
                )
                repository.insertObservation(newObservation)
            }
            data.outcome.newPlaces.forEach { place ->
                val newPlace = PlaceEntity(
                    id = place.id,
                    caseId = caseId,
                    name = place.name,
                    description = place.description
                )
                repository.insertPlace(newPlace)
            }
            data.outcome.newTestimonies.forEach { testimony ->
                val newTestimony = TestimonyEntity(
                    characterId = testimony.characterId,
                    caseId = caseId,
                    content = testimony.content
                )
                repository.insertTestimony(newTestimony)
            }
            val newChat = ChatHistoryEntity(
                caseId = caseId,
                user = user,
                model = model,
                message = data.message,
                timeStamp = System.currentTimeMillis()
            )
            repository.insertChatHistory(newChat)
        }
    }
}