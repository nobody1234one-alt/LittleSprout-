package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.littleSproutDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "little_sprout_prefs"
)

data class UserPrefs(
    val selectedMonth: Int = 6,
    val bookmarkedGuideIds: Set<String> = emptySet(),
    val checkedMilestoneIds: Set<String> = emptySet(),
    val triedFoodIds: Set<String> = emptySet(),
    val checkedSafetyIds: Set<String> = emptySet(),
    val useDarkThemeOverride: Boolean? = null,
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val SELECTED_MONTH = intPreferencesKey("selected_month")
        val BOOKMARKED_GUIDES = stringSetPreferencesKey("bookmarked_guides")
        val CHECKED_MILESTONES = stringSetPreferencesKey("checked_milestones")
        val TRIED_FOODS = stringSetPreferencesKey("tried_foods")
        val CHECKED_SAFETY = stringSetPreferencesKey("checked_safety")
        val DARK_THEME_SET = booleanPreferencesKey("dark_theme_set")
        val DARK_THEME_VALUE = booleanPreferencesKey("dark_theme_value")
    }

    val prefsFlow: Flow<UserPrefs> = context.littleSproutDataStore.data.map { prefs ->
        val darkOverride = if (prefs[Keys.DARK_THEME_SET] == true) {
            prefs[Keys.DARK_THEME_VALUE] ?: false
        } else {
            null
        }
        UserPrefs(
            selectedMonth = (prefs[Keys.SELECTED_MONTH] ?: 6).coerceIn(6, 12),
            bookmarkedGuideIds = prefs[Keys.BOOKMARKED_GUIDES] ?: emptySet(),
            checkedMilestoneIds = prefs[Keys.CHECKED_MILESTONES] ?: emptySet(),
            triedFoodIds = prefs[Keys.TRIED_FOODS] ?: emptySet(),
            checkedSafetyIds = prefs[Keys.CHECKED_SAFETY] ?: emptySet(),
            useDarkThemeOverride = darkOverride,
        )
    }

    suspend fun setSelectedMonth(month: Int) {
        context.littleSproutDataStore.edit { prefs ->
            prefs[Keys.SELECTED_MONTH] = month.coerceIn(6, 12)
        }
    }

    suspend fun toggleBookmark(guideId: String) {
        toggleInSet(Keys.BOOKMARKED_GUIDES, guideId)
    }

    suspend fun toggleMilestone(milestoneId: String) {
        toggleInSet(Keys.CHECKED_MILESTONES, milestoneId)
    }

    suspend fun toggleTriedFood(foodId: String) {
        toggleInSet(Keys.TRIED_FOODS, foodId)
    }

    suspend fun toggleSafetyItem(safetyId: String) {
        toggleInSet(Keys.CHECKED_SAFETY, safetyId)
    }

    suspend fun setDarkThemeOverride(dark: Boolean?) {
        context.littleSproutDataStore.edit { prefs ->
            if (dark == null) {
                prefs[Keys.DARK_THEME_SET] = false
            } else {
                prefs[Keys.DARK_THEME_SET] = true
                prefs[Keys.DARK_THEME_VALUE] = dark
            }
        }
    }

    private suspend fun toggleInSet(key: Preferences.Key<Set<String>>, itemId: String) {
        context.littleSproutDataStore.edit { prefs ->
            val current = prefs[key] ?: emptySet()
            prefs[key] = if (itemId in current) current - itemId else current + itemId
        }
    }
}
