package com.pgkchamps.vaz2108_clicker.Data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

enum class AchievementId {
    CLICKS_1000,
    CLICKS_2108,
    ALL_CARS_BOUGHT
}

class Achievement(
    val id: AchievementId,
    val titleRu: String,
    val titleEn: String,
    val descriptionRu: String,
    val descriptionEn: String,
    val tagRu: String? = null,
    val tagEn: String? = null
) {
    var isUnlocked by mutableStateOf(false)

    fun title(lang: AppLanguage) = if (lang == AppLanguage.RU) titleRu else titleEn
    fun description(lang: AppLanguage) = if (lang == AppLanguage.RU) descriptionRu else descriptionEn
    fun tag(lang: AppLanguage) = if (lang == AppLanguage.RU) tagRu else tagEn
}