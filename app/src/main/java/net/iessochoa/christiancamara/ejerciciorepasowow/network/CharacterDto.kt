package net.iessochoa.christiancamara.ejerciciorepasowow.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    @SerialName("id") val id: Int,
    @SerialName("name") val name: String,
    @SerialName("race") val race: String,
    @SerialName("class") val characterClass: String,
    @SerialName("faction") val faction: String,
    @SerialName("imageUrl") val imageUrl: String
)