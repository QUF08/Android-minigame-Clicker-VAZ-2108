package com.pgkchamps.vaz2108_clicker.Data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.pgkchamps.vaz2108_clicker.R

object GameState {
    private var prefs: SharedPreferences? = null

    var isShopOpened by mutableStateOf(false)
    var modificationOpened by mutableStateOf<Modification?>(null)
    var balance by mutableStateOf(0)
    var clickPower by mutableStateOf(1)
    var currentCarImage by mutableStateOf(R.drawable._2108__photoroom_1_)
    var showWinDialog by mutableStateOf(false)


    // Проверка на админа для бесконечного баланса
    val isAdmin: Boolean
        get() = SignUp.currentUser == "VAZ"

    val modifications = listOf(
        Modification(id = 0, name = "Сток", price = 0, imageRes = R.drawable._2108__photoroom_1_, clickPower = 1),
        Modification(id = 1, name = "Strituha", price = 100, imageRes = R.drawable._2108_strit_photoroom_1_, clickPower = 6),
        Modification(id = 2, name = "Azelow", price = 300, imageRes = R.drawable.azelove_2108_photoroom_1_, clickPower = 15),
        Modification(id = 3, name = "Stance", price = 1001, imageRes = R.drawable.stance_2108_photoroom_1_, clickPower = 22),
        Modification(id = 4, name = "BPAN", price = 2100, imageRes = R.drawable.bpan_2108_photoroom_1_, clickPower = 22),
        Modification(id = 5, name = "Drag", price = 4000, imageRes = R.drawable.drag_2108_photoroom_1_, clickPower = 50),
    )

    fun initStorage(context: Context) {
        prefs = context.getSharedPreferences("vaz_clicker_save", Context.MODE_PRIVATE)
        loadProgress()
    }

    // Загружает данные текущего пользователя (или сбрасывает в ноль, если вышел)
    fun loadProgress() {
        val prefix = SignUp.currentUser ?: "guest"

        balance = prefs?.getInt("${prefix}_balance", 0) ?: 0
        clickPower = prefs?.getInt("${prefix}_clickPower", 1) ?: 1
        currentCarImage = prefs?.getInt("${prefix}_carImage", R.drawable._2108__photoroom_1_)
            ?: R.drawable._2108__photoroom_1_

        modifications.forEach { mod ->
            mod.isBought = if (mod.id == 0) {
                true
            } else {
                prefs?.getBoolean("${prefix}_mod_${mod.id}", false) ?: false
            }
        }
    }

    private fun save() {
        val prefix = SignUp.currentUser ?: "guest"
        prefs?.edit()?.apply {
            putInt("${prefix}_balance", balance)
            putInt("${prefix}_clickPower", clickPower)
            putInt("${prefix}_carImage", currentCarImage)
            modifications.forEach { mod ->
                putBoolean("${prefix}_mod_${mod.id}", mod.isBought)
            }
            apply()
        }
    }

    fun onTap() {
        if (!isAdmin) {
            balance += clickPower
            save()
        }
    }
    fun resetProgress() {
        balance = 0
        clickPower = 1
        currentCarImage = R.drawable._2108__photoroom_1_
        modifications.forEach { mod ->
            mod.isBought = (mod.id == 0)
        }
        save()
        isShopOpened = false // закрываем магазин и возвращаемся на главный экран
    }



    fun SelectMyModif(mod: Modification) {
        if (mod.isBought) {
            currentCarImage = mod.imageRes
            clickPower = mod.clickPower
            save()
        } else if (isAdmin || balance >= mod.price) {
            if (!isAdmin) {
                balance -= mod.price
            }
            mod.isBought = true
            clickPower = mod.clickPower
            currentCarImage = mod.imageRes
            save()

            // Вот сюда: сработает только один раз в момент покупки "Drag"
            if (mod.id == 5) {
                showWinDialog = true
            }
        }
    }

}