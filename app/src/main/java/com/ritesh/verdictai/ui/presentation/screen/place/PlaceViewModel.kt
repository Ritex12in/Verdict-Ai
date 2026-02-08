package com.ritesh.verdictai.ui.presentation.screen.place

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ritesh.verdictai.data.local.history.PlaceEntity
import com.ritesh.verdictai.repository.CaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlaceViewModel @Inject constructor(
    private val repository: CaseRepository
): ViewModel() {
    val caseId = "123456789"

    private val _places = MutableStateFlow(emptyList<PlaceEntity>())
    val places: StateFlow<List<PlaceEntity>> get() = _places

    init {
        viewModelScope.launch {
            repository.getPlacesByCase(caseId).collect {
                _places.value = it
            }
        }
    }
}