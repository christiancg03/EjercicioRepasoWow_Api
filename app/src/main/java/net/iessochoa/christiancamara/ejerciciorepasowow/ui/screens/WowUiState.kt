package net.iessochoa.christiancamara.ejerciciorepasowow.ui.screens

import net.iessochoa.christiancamara.ejerciciorepasowow.network.CharacterDto

sealed interface WowUiState {
    data object Loading : WowUiState
    data object Error : WowUiState
    data class Success(val characters : List<CharacterDto>) : WowUiState
}