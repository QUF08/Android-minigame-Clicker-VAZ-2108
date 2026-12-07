package com.pgkchamps.vaz2108_clicker.Data

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

data class AppStrings(
    // Навигация
    val navSettings: String,
    val navAchievements: String,
    val navHome: String,
    val navShop: String,
    val navAccount: String,

    // Кликер
    val balanceLabel: String,
    val clickSuffix: String,
    val loginBtn: String,
    val shopBtn: String,

    // Магазин и детали
    val stockName: String,
    val shopTitle: String,
    val detailTitle: String,
    val boughtBadge: String,
    val selectedBadge: String,
    val priceLabel: String,
    val clicksWord: String,
    val equippedBtn: String,
    val equipBtn: String,
    val buyFor: (Int) -> String,
    val notEnoughTaps: (Int, Int) -> String,
    val perClickSuffix: (Int) -> String,
    val modDescription: (Int) -> String,
    val resetBtn: String,
    val backDesc: String,

    // Аккаунт и авторизация
    val accountTitle: String,
    val roleAdmin: String,
    val rolePlayer: String,
    val balanceClicksStat: (String) -> String,
    val carsOpenedStat: (Int, Int) -> String,
    val achievementsOpenedStat: (Int, Int) -> String,
    val logoutBtn: String,
    val authLoginTitle: String,
    val authRegisterTitle: String,
    val loginField: String,
    val passwordField: String,
    val showPassword: String,
    val signInBtn: String,
    val signUpBtn: String,

    // Ошибки авторизации
    val errEmptyLogin: String,
    val errInvalidLogin: String,
    val errEmptyPassword: String,
    val errPasswordSpaces: String,
    val errInvalidPassword: String,
    val errWrongCreds: String,
    val errUserExists: String,

    // Достижения
    val achievementsTitle: String,
    val filterUnlocked: String,
    val filterAvailable: String,
    val emptyUnlockedAchievements: String,
    val emptyAvailableAchievements: String,
    val achievementBannerHeader: String,
    val unlockedLabel: String,
    val lockedLabel: String,

    // Настройки
    val settingsTitle: String,
    val appearanceSection: String,
    val themeLabel: String,
    val darkThemeName: String,
    val lightThemeName: String,
    val languageLabel: String,
    val infoSection: String,
    val localDataNotice: String,
    val appVersionLabel: (String) -> String,

    // Диалог выхода
    val exitDialogTitle: String,
    val cancelBtn: String,
    val exitBtn: String
)

val RuStrings = AppStrings(
    navSettings = "Настройки",
    navAchievements = "Достижения",
    navHome = "Главная",
    navShop = "Тюнинг",
    navAccount = "Аккаунт",

    balanceLabel = "Баланс",
    clickSuffix = "клик",
    loginBtn = "Вход",
    shopBtn = "Магазин тюнинга",

    stockName = "Сток",
    shopTitle = "Магазин тюнинга",
    detailTitle = "Детали тюнинга",
    boughtBadge = "Куплено",
    selectedBadge = "Выбрано",
    priceLabel = "Цена:",
    clicksWord = "кликов",
    equippedBtn = "Установлено",
    equipBtn = "Установить",
    buyFor = { price -> "Купить за $price" },
    notEnoughTaps = { bal, price -> "Не хватает тапов ($bal/$price)" },
    perClickSuffix = { power -> "+$power за клик" },
    modDescription = { power -> "Эта модификация ВАЗ-2108 даст вам +$power за клик." },
    resetBtn = "Сброс",
    backDesc = "Назад",

    accountTitle = "Аккаунт",
    roleAdmin = "Админ",
    rolePlayer = "Игрок",
    balanceClicksStat = { bal -> "Кликов на балансе: $bal" },
    carsOpenedStat = { bought, total -> "Открыто авто: $bought/$total" },
    achievementsOpenedStat = { unlocked, total -> "Достижений: $unlocked/$total" },
    logoutBtn = "Выйти из аккаунта",
    authLoginTitle = "Вход",
    authRegisterTitle = "Регистрация",
    loginField = "Логин",
    passwordField = "Пароль",
    showPassword = "Показывать пароль",
    signInBtn = "Войти",
    signUpBtn = "Зарегистрироваться",

    errEmptyLogin = "Введите логин",
    errInvalidLogin = "Логин от 3 символов без пробелов",
    errEmptyPassword = "Введите пароль",
    errPasswordSpaces = "Пароль не должен содержать пробелы",
    errInvalidPassword = "Пароль от 4 символов без пробелов",
    errWrongCreds = "Неверный логин или пароль",
    errUserExists = "Такой логин уже занят",

    achievementsTitle = "Достижения",
    filterUnlocked = "Полученные",
    filterAvailable = "Возможные",
    emptyUnlockedAchievements = "Пока нет полученных достижений",
    emptyAvailableAchievements = "Все достижения уже получены!",
    achievementBannerHeader = "Достижение открыто!",
    unlockedLabel = "Получено",
    lockedLabel = "Не получено",

    settingsTitle = "Настройки",
    appearanceSection = "Внешний вид и язык",
    themeLabel = "Тема оформления",
    darkThemeName = "Тёмная",
    lightThemeName = "Светлая",
    languageLabel = "Язык приложения",
    infoSection = "Справка",
    localDataNotice = "Вся информация об аккаунте и прогрессе сохраняется локально на вашем устройстве. Ответственность за сохранность данных несёте вы сами.",
    appVersionLabel = { ver -> "Версия приложения: $ver" },

    exitDialogTitle = "Выйти из приложения?",
    cancelBtn = "Отмена",
    exitBtn = "Выйти"
)

val EnStrings = AppStrings(
    navSettings = "Settings",
    navAchievements = "Awards",
    navHome = "Home",
    navShop = "Tuning",
    navAccount = "Account",

    balanceLabel = "Balance",
    clickSuffix = "click",
    loginBtn = "Sign In",
    shopBtn = "Tuning Shop",

    stockName = "Stock",
    shopTitle = "Tuning Shop",
    detailTitle = "Tuning Details",
    boughtBadge = "Owned",
    selectedBadge = "Selected",
    priceLabel = "Price:",
    clicksWord = "clicks",
    equippedBtn = "Equipped",
    equipBtn = "Equip",
    buyFor = { price -> "Buy for $price" },
    notEnoughTaps = { bal, price -> "Not enough clicks ($bal/$price)" },
    perClickSuffix = { power -> "+$power per click" },
    modDescription = { power -> "This VAZ-2108 modification gives you +$power per click." },
    resetBtn = "Reset",
    backDesc = "Back",

    accountTitle = "Account",
    roleAdmin = "Admin",
    rolePlayer = "Player",
    balanceClicksStat = { bal -> "Clicks balance: $bal" },
    carsOpenedStat = { bought, total -> "Cars unlocked: $bought/$total" },
    achievementsOpenedStat = { unlocked, total -> "Achievements: $unlocked/$total" },
    logoutBtn = "Log out",
    authLoginTitle = "Sign In",
    authRegisterTitle = "Register",
    loginField = "Username",
    passwordField = "Password",
    showPassword = "Show password",
    signInBtn = "Sign In",
    signUpBtn = "Register",

    errEmptyLogin = "Enter username",
    errInvalidLogin = "Username must be 3+ chars without spaces",
    errEmptyPassword = "Enter password",
    errPasswordSpaces = "Password must not contain spaces",
    errInvalidPassword = "Password must be 4+ chars without spaces",
    errWrongCreds = "Invalid username or password",
    errUserExists = "This username is already taken",

    achievementsTitle = "Achievements",
    filterUnlocked = "Unlocked",
    filterAvailable = "Available",
    emptyUnlockedAchievements = "No unlocked achievements yet",
    emptyAvailableAchievements = "All achievements are unlocked!",
    achievementBannerHeader = "Achievement unlocked!",
    unlockedLabel = "Unlocked",
    lockedLabel = "Locked",

    settingsTitle = "Settings",
    appearanceSection = "Appearance & Language",
    themeLabel = "Theme",
    darkThemeName = "Dark",
    lightThemeName = "Light",
    languageLabel = "App language",
    infoSection = "About",
    localDataNotice = "All account information and game progress are stored locally on your device. You are solely responsible for backing up and keeping your data safe.",
    appVersionLabel = { ver -> "App version: $ver" },

    exitDialogTitle = "Exit the app?",
    cancelBtn = "Cancel",
    exitBtn = "Exit"
)

val LocalStrings = staticCompositionLocalOf { RuStrings }

val strings: AppStrings
    @Composable
    @ReadOnlyComposable
    get() = LocalStrings.current
fun Modification.localizedName(s: AppStrings): String =
    if (id == 0) s.stockName else name