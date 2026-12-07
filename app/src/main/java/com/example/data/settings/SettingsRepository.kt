package com.example.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Locale

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "vkusdoma_settings")

enum class AppLanguage(val key: String) {
    SYSTEM("system"),
    RU("ru"),
    EN("en");

    companion object {
        fun fromKey(raw: String?): AppLanguage =
            entries.firstOrNull { it.key == raw } ?: SYSTEM
    }
}

enum class AppThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark"),
    MATCHA("matcha"),
    OCEAN("ocean"),
    SUNSET("sunset"),
    MIDNIGHT("midnight");

    fun resolveIsDark(systemDark: Boolean): Boolean = when (this) {
        SYSTEM -> systemDark
        LIGHT, MATCHA, OCEAN, SUNSET -> false
        DARK, MIDNIGHT -> true
    }

    companion object {
        fun fromKey(raw: String?): AppThemeMode =
            entries.firstOrNull { it.key == raw } ?: SYSTEM
    }
}

enum class BlurIntensity(val key: String, val scale: Float) {
    OFF("off", 0f),
    SUBTLE("subtle", 0.55f),
    RICH("rich", 1.0f);

    companion object {
        fun fromKey(raw: String?): BlurIntensity =
            entries.firstOrNull { it.key == raw } ?: RICH
    }
}

data class AppSettings(
    val language: AppLanguage = AppLanguage.SYSTEM,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val blurIntensity: BlurIntensity = BlurIntensity.RICH,
    val hapticsEnabled: Boolean = true,
    val keepScreenOnWhileCooking: Boolean = true,
    val timerSoundEnabled: Boolean = true
)

fun resolveUseEnglish(language: AppLanguage): Boolean = when (language) {
    AppLanguage.EN -> true
    AppLanguage.RU -> false
    AppLanguage.SYSTEM -> Locale.getDefault().language.lowercase().startsWith("en")
}

class SettingsRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val BLUR_INTENSITY = stringPreferencesKey("blur_intensity")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val KEEP_SCREEN_ON = booleanPreferencesKey("keep_screen_on")
        val TIMER_SOUND = booleanPreferencesKey("timer_sound")
    }

    val settingsFlow: Flow<AppSettings> = context.settingsDataStore.data.map { prefs ->
        AppSettings(
            language = AppLanguage.fromKey(prefs[Keys.LANGUAGE]),
            themeMode = AppThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            blurIntensity = BlurIntensity.fromKey(prefs[Keys.BLUR_INTENSITY]),
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            keepScreenOnWhileCooking = prefs[Keys.KEEP_SCREEN_ON] ?: true,
            timerSoundEnabled = prefs[Keys.TIMER_SOUND] ?: true
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.settingsDataStore.edit { it[Keys.LANGUAGE] = language.key }
    }

    suspend fun setThemeMode(themeMode: AppThemeMode) {
        context.settingsDataStore.edit { it[Keys.THEME_MODE] = themeMode.key }
    }

    suspend fun setBlurIntensity(intensity: BlurIntensity) {
        context.settingsDataStore.edit { it[Keys.BLUR_INTENSITY] = intensity.key }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
    }

    suspend fun setKeepScreenOn(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.KEEP_SCREEN_ON] = enabled }
    }

    suspend fun setTimerSoundEnabled(enabled: Boolean) {
        context.settingsDataStore.edit { it[Keys.TIMER_SOUND] = enabled }
    }

    suspend fun resetDefaults() {
        context.settingsDataStore.edit { it.clear() }
    }
}
