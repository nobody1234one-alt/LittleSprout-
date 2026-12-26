package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

enum class MainTab(val label: String) {
    HOME("Guide"),
    MONTHS("6–12 Mo"),
    FEEDING("Solids"),
    TRACK("Track"),
    SAFETY("Care"),
}

enum class GuideCategory(val title: String) {
    HANDLING("Handling & Holding"),
    SLEEP("Sleep & Naps"),
    DAILY_CARE("Daily Care"),
    PLAY("Play & Bonding"),
    HEALTH("Health & Teething"),
    SAFETY("Safety & First Aid"),
}

enum class FoodCategory(val label: String) {
    ALL("All"),
    IRON_RICH("Iron-Rich"),
    PRODUCE("Fruits & Veg"),
    GRAINS("Grains & Carbs"),
    PROTEIN("Protein & Dairy"),
    ALLERGEN("Top Allergens"),
}

enum class SafetyRoom(val title: String) {
    LIVING("Living Area"),
    KITCHEN("Kitchen & Dining"),
    BEDROOM("Sleep & Nursery"),
    BATH("Bath & Changing"),
    TRAVEL("On the Go"),
}

@Immutable
data class MilestoneItem(
    val id: String,
    val month: Int,
    val domain: String,
    val text: String,
)

@Immutable
data class SampleDaySlot(
    val time: String,
    val activity: String,
    val detail: String,
)

@Immutable
data class MonthGuide(
    val month: Int,
    val title: String,
    val tagline: String,
    val summary: String,
    val wakeWindow: String,
    val napsPerDay: String,
    val totalSleepHours: String,
    val milkIntake: String,
    val solidMeals: String,
    val handlingFocus: List<String>,
    val motorSkills: List<String>,
    val communicationAndSocial: List<String>,
    val playActivities: List<String>,
    val parentWatchouts: List<String>,
    val sampleSchedule: List<SampleDaySlot>,
    val milestones: List<MilestoneItem>,
    val pediatricCheckupNote: String?,
)

@Immutable
data class CareStep(
    val stepNumber: Int,
    val title: String,
    val instruction: String,
)

@Immutable
data class CareGuide(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: GuideCategory,
    val readMinutes: Int,
    val ageTag: String,
    @DrawableRes val imageRes: Int? = null,
    val keyTakeaways: List<String>,
    val steps: List<CareStep>,
    val proTip: String,
    val avoidWarning: String? = null,
)

@Immutable
data class BabyFood(
    val id: String,
    val name: String,
    val category: FoodCategory,
    val isTopAllergen: Boolean = false,
    val startMonth: Int,
    val prep6to8Months: String,
    val prep9to12Months: String,
    val keyNutrients: String,
    val safetyNote: String,
)

@Immutable
data class AvoidFoodItem(
    val name: String,
    val reason: String,
    val safeAlternative: String,
)

@Immutable
data class SafetyChecklistItem(
    val id: String,
    val room: SafetyRoom,
    val title: String,
    val whyItMatters: String,
)

@Immutable
data class EmergencyComparison(
    val aspect: String,
    val gagging: String,
    val choking: String,
)

@Immutable
data class FeverRow(
    val tempRange: String,
    val label: String,
    val action: String,
    val urgent: Boolean,
)

@Immutable
data class VaccineCheckup(
    val monthLabel: String,
    val screenings: List<String>,
    val typicalVaccines: List<String>,
    val parentQuestions: List<String>,
)

@Immutable
data class SearchResult(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val target: SearchTarget,
)

sealed interface SearchTarget {
    data class OpenGuide(val guideId: String) : SearchTarget
    data class OpenMonth(val month: Int) : SearchTarget
    data class OpenFood(val foodId: String) : SearchTarget
    data object OpenSafetyChecklist : SearchTarget
    data object OpenEmergencyGuide : SearchTarget
    data object OpenHomeRemedies : SearchTarget
    data object OpenProductsNeeded : SearchTarget
    data object OpenTracker : SearchTarget
}
