package com.ritesh.verdictai.ui.presentation.screen.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ritesh.verdictai.data.local.history.CharacterEntity
import com.ritesh.verdictai.data.local.history.TestimonyEntity
import com.ritesh.verdictai.repository.CaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val repository: CaseRepository
): ViewModel() {

    private val _characters = MutableStateFlow(emptyList<CharacterEntity>())
    val characters: StateFlow<List<CharacterEntity>> get() = _characters

    private val _testimonies = MutableStateFlow(emptyList<TestimonyEntity>())
    val testimonies: StateFlow<List<TestimonyEntity>> get() = _testimonies

    val caseId = "123456789"

    init {
        viewModelScope.launch {
            repository.getCharactersByCase(caseId).collect {
                _characters.value = it
            }
        }
    }

    fun getTestimonies(charId: String){
        viewModelScope.launch {
            _testimonies.value = repository.getTestimonies(caseId, charId).first()
        }
    }
}