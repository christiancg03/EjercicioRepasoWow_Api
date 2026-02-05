package net.iessochoa.christiancamara.ejerciciorepasowow.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import net.iessochoa.christiancamara.ejerciciorepasowow.data.WowRepository

class WowViewModel : ViewModel(){
    private val _uiState = MutableStateFlow<WowUiState>(WowUiState.Loading)
    val uiState : StateFlow<WowUiState> = _uiState

    init {
        fetchCharacters()
    }

    private fun fetchCharacters(){
        viewModelScope.launch {
            _uiState.value = WowUiState.Loading
            try {
                val list = WowRepository.apiService.getCharacters()
                _uiState.value = WowUiState.Success(list)
            } catch (e: Exception){
                _uiState.value = WowUiState.Error
            }
        }
    }

}