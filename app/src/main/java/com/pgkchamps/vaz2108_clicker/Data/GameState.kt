package com.pgkchamps.vaz2108_clicker.Data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.pgkchamps.vaz2108_clicker.R

enum class AppTab {
    Settings,
    Achievements,
    Clicker,
    Shop,
    Account
}

enum class AchievementFilter {
    UNLOCKED,
    AVAILABLE
}

object GameState {
    private var prefs: SharedPreferences? = null

    var currentTab by mutableStateOf(AppTab.Clicker)
    var achievementFilter by mutableStateOf(AchievementFilter.UNLOCKED)
    var modificationOpened by mutableStateOf<Modification?>(null)

    var balance by mutableStateOf(0)
    var totalClicks by mutableStateOf(0)
    var clickPower by mutableStateOf(1)
    var currentCarImage by mutableStateOf(R.drawable._2108__photoroom_1_)

    val bannerQueue = mutableStateListOf<Achievement>()

    val isAdmin: Boolean
        get() = SignUp.currentUser == "VAZ"

    val modifications = listOf(
        Modification(id = 0, name = "Сток", price = 0, imageRes = R.drawable._2108__photoroom_1_, clickPower = 1),
        Modification(id = 1, name = "Strituha", price = 100, imageRes = R.drawable._2108_strit_photoroom_1_, clickPower = 8),
        Modification(id = 2, name = "Azelow", price = 555, imageRes = R.drawable.azelove_2108_photoroom_1_, clickPower = 16),
        Modification(id = 3, name = "Stance", price = 2108, imageRes = R.drawable.stance_2108_photoroom_1_, clickPower = 22),
        Modification(id = 4, name = "BPAN", price = 4000, imageRes = R.drawable.bpan_2108_photoroom_1_, clickPower = 28),
        Modification(id = 5, name = "Drag", price = 6000, imageRes = R.drawable.drag_2108_photoroom_1_, clickPower = 50)
    )

    val achievements = listOf(
        Achievement(
            id = AchievementId.CLICKS_1000,
            titleRu = "Первая тысяча",
            titleEn = "First Thousand",
            descriptionRu = "Наберите 1 000 кликов за всё время.",
            descriptionEn = "Reach 1,000 total clicks."
        ),
        Achievement(
            id = AchievementId.CLICKS_2108,
            titleRu = "2108 кликов",
            titleEn = "2108 Clicks",
            descriptionRu = "Пасхалко",
            descriptionEn = "Easter egg",
            tagRu = "ВАЗ",
            tagEn = "VAZ"
        ),
        Achievement(
            id = AchievementId.ALL_CARS_BOUGHT,
            titleRu = "Полный гараж",
            titleEn = "Full Garage",
            descriptionRu = "Купите абсолютно все модификации ВАЗ-2108.",
            descriptionEn = "Purchase every VAZ-2108 modification in the shop."
        )
    )

    fun initStorage(context: Context) {
        prefs = context.getSharedPreferences("vaz_clicker_save", Context.MODE_PRIVATE)
        loadProgress()
    }

    fun loadProgress() {
        val prefix = SignUp.currentUser ?: "guest"

        balance = prefs?.getInt("${prefix}_balance", 0) ?: 0
        totalClicks = prefs?.getInt("${prefix}_totalClicks", balance) ?: balance
        clickPower = prefs?.getInt("${prefix}_clickPower", 1) ?: 1

        val savedModId = prefs?.getInt("${prefix}_selectedModId", 0) ?: 0
        val selectedMod = modifications.find { it.id == savedModId } ?: modifications[0]
        currentCarImage = selectedMod.imageRes

        modifications.forEach { mod ->
            mod.isBought = if (mod.id == 0) {
                true
            } else {
                prefs?.getBoolean("${prefix}_mod_${mod.id}", false) ?: false
            }
        }

        achievements.forEach { ach ->
            ach.isUnlocked = prefs?.getBoolean("${prefix}_ach_${ach.id.name}", false) ?: false
        }

        bannerQueue.clear()
        checkAchievements(showBanner = false)
    }

    private fun save() {
        val prefix = SignUp.currentUser ?: "guest"
        val currentModId = modifications.find { it.imageRes == currentCarImage }?.id ?: 0

        prefs?.edit()?.apply {
            putInt("${prefix}_balance", balance)
            putInt("${prefix}_totalClicks", totalClicks)
            putInt("${prefix}_clickPower", clickPower)
            putInt("${prefix}_selectedModId", currentModId)
            modifications.forEach { mod ->
                putBoolean("${prefix}_mod_${mod.id}", mod.isBought)
            }
            achievements.forEach { ach ->
                putBoolean("${prefix}_ach_${ach.id.name}", ach.isUnlocked)
            }
            apply()
        }
    }

    fun onTap() {
        if (!isAdmin) {
            balance += clickPower
            totalClicks += clickPower
            checkAchievements(showBanner = true)
            save()
        }
    }

    fun resetProgress() {
        balance = 0
        totalClicks = 0
        clickPower = 1
        currentCarImage = R.drawable._2108__photoroom_1_
        modifications.forEach { mod ->
            mod.isBought = (mod.id == 0)
        }
        achievements.forEach { ach ->
            ach.isUnlocked = false
        }
        bannerQueue.clear()
        save()
        modificationOpened = null
        currentTab = AppTab.Clicker
    }

    fun SelectMyModif(mod: Modification) {
        if (mod.isBought) {
            currentCarImage = mod.imageRes
            clickPower = mod.clickPower
            save()
            modificationOpened = null
            currentTab = AppTab.Clicker
        } else if (isAdmin || balance >= mod.price) {
            if (!isAdmin) {
                balance -= mod.price
            }
            mod.isBought = true
            clickPower = mod.clickPower
            currentCarImage = mod.imageRes
            checkAchievements(showBanner = true)
            save()
            modificationOpened = null
            currentTab = AppTab.Clicker
        }
    }

    private fun checkAchievements(showBanner: Boolean) {
        fun unlock(id: AchievementId) {
            val ach = achievements.find { it.id == id } ?: return
            if (!ach.isUnlocked) {
                ach.isUnlocked = true
                if (showBanner && bannerQueue.none { it.id == id }) {
                    bannerQueue.add(ach)
                }
            }
        }

        if (totalClicks >= 1000) unlock(AchievementId.CLICKS_1000)
        if (totalClicks >= 2108) unlock(AchievementId.CLICKS_2108)
        if (modifications.all { it.isBought }) unlock(AchievementId.ALL_CARS_BOUGHT)
    }

    fun dismissBanner(ach: Achievement) {
        bannerQueue.remove(ach)
    }

    fun openUnlockedAchievements(ach: Achievement) {
        dismissBanner(ach)
        modificationOpened = null
        achievementFilter = AchievementFilter.UNLOCKED
        currentTab = AppTab.Achievements
    }
}