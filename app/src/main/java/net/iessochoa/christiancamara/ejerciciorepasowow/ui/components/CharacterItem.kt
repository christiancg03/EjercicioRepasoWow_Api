package net.iessochoa.christiancamara.ejerciciorepasowow.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import net.iessochoa.christiancamara.ejerciciorepasowow.network.CharacterDto

@Composable
fun CharacterItem(character : CharacterDto){
    Card(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                modifier = Modifier.size(80.dp)
            )
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(text = character.name, style = MaterialTheme.typography.titleLarge)
                Text(text = "${character.race} ${character.characterClass}")
                Text(text = "Faction: ${character.faction}")
            }
        }
    }
}