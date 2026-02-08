package com.ritesh.verdictai.ui.presentation.screen.clue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ritesh.verdictai.data.local.history.ClueEntity
import com.ritesh.verdictai.repository.CaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClueViewModel @Inject constructor(
    private val repository: CaseRepository
): ViewModel() {
    val caseId = "123456789"

    private val  _clues = MutableStateFlow(emptyList<ClueEntity>())
    val clues: StateFlow<List<ClueEntity>> get() = _clues

    init {
        viewModelScope.launch {
            repository.getCluesByCase(caseId).collect {
                _clues.value = it
            }
        }
    }
}