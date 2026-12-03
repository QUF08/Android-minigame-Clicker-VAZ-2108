package com.pgkchamps.vaz2108_clicker.Data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Modification (
    val id: Int,
    val name: String,
    val price: Int,
    val imageRes: Int,
    val clickPower: Int,
    val description: String = "Эта модификация ВАЗ-2108 даст вам +${clickPower} за клик."
){
    var isBought by mutableStateOf(false)
}