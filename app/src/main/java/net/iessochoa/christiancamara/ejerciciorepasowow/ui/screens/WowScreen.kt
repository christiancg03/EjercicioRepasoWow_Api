package net.iessochoa.christiancamara.ejerciciorepasowow.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import net.iessochoa.christiancamara.ejerciciorepasowow.ui.components.CharacterItem

@Composable
fun WowScreen(modifier: Modifier = Modifier){
    val viewModel: WowViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = modifier.fillMaxSize()){
        when(val state = uiState){
            is WowUiState.Loading -> CircularProgressIndicator()
            is WowUiState.Error -> Text("Error de conexión")
            is WowUiState.Success -> {
                LazyColumn {
                    items(state.characters){ character ->
                        CharacterItem(character)
                    }
                }
            }
        }
    }

}