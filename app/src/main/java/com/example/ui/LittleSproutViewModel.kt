package com.example.ui

import android.content.Context
import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CareGuidesData
import com.example.data.FeedingData
import com.example.data.FoodCategory
import com.example.data.HomeRemediesData
import com.example.data.MainTab
import com.example.data.MonthByMonthData
import com.example.data.PreferencesRepository
import com.example.data.RecommendationsAndProductsData
import com.example.data.SafetyHealthData
import com.example.data.SearchResult
import com.example.data.SearchTarget
import com.example.data.UserPrefs
import com.example.data.local.CareLogEntity
import com.example.data.local.CareTrackerRepository
import com.example.data.local.ProductItemEntity
import com.example.data.local.ReminderEntity
import com.example.notifications.ReminderScheduler
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Immutable
sealed interface OverlayScreen {
    data class GuideDetail(val guideId: String) : OverlayScreen
    data object Search : OverlayScreen
    data object EmergencyGuide : OverlayScreen
}

enum class TimerKind(val label: String, val logType: String, val defaultPresetSec: Int) {
    FEED_LEFT("Feed L", "FEED", 15 * 60),
    FEED_RIGHT("Feed R", "FEED", 15 * 60),
    BOTTLE("Bottle", "FEED", 20 * 60),
    SLEEP("Nap / Sleep", "SLEEP", 60 * 60),
    TUMMY_TIME("Tummy Time", "GROWTH", 10 * 60),
    REMEDY_WAIT("Next Dose", "HEALTH", 4 * 60 * 60),
}

@Immutable
data class TimerState(
    val kind: TimerKind = TimerKind.FEED_LEFT,
    val isRunning: Boolean = false,
    val isCountdown: Boolean = false,
    val countdownTargetSec: Int = 15 * 60,
    val accumulatedMillis: Long = 0L,
    val startedAtMillis: Long = 0L,
    val displayElapsedSec: Long = 0L,
) {
    val remainingSec: Long
        get() = (countdownTargetSec - displayElapsedSec).coerceAtLeast(0L)
}

@Immutable
data class LittleSproutUiState(
    val activeTab: MainTab = MainTab.HOME,
    val selectedMonth: Int = 6,
    val foodFilter: FoodCategory = FoodCategory.ALL,
    val foodQuery: String = "",
    val searchQuery: String = "",
    val showOnlyBookmarked: Boolean = false,
    val bookmarkedGuideIds: Set<String> = emptySet(),
    val checkedMilestoneIds: Set<String> = emptySet(),
    val triedFoodIds: Set<String> = emptySet(),
    val checkedSafetyIds: Set<String> = emptySet(),
    val useDarkThemeOverride: Boolean? = null,
    val overlayStack: List<OverlayScreen> = emptyList(),
    val focusedFoodId: String? = null,
    val safetySubSection: Int = 0, // 0=Library, 1=Remedies, 2=Products, 3=Baby-Proof, 4=Health
    val trackSubSection: Int = 0,  // 0=Timer, 1=Logs, 2=Reminders
    val timer: TimerState = TimerState(),
    val careLogs: List<CareLogEntity> = emptyList(),
    val reminders: List<ReminderEntity> = emptyList(),
    val products: List<ProductItemEntity> = emptyList(),
    val productCategoryFilter: String = "All",
    val showOnlyNeededProducts: Boolean = false,
    val lastTimerSavedMessage: String? = null,
) {
    val currentOverlay: OverlayScreen? get() = overlayStack.lastOrNull()
    val currentMonthGuide get() = MonthByMonthData.byMonth(selectedMonth)
}

class LittleSproutViewModel(
    private val prefsRepository: PreferencesRepository,
    private val trackerRepository: CareTrackerRepository,
) : ViewModel() {

    private val _activeTab = MutableStateFlow(MainTab.HOME)
    private val _foodFilter = MutableStateFlow(FoodCategory.ALL)
    private val _foodQuery = MutableStateFlow("")
    private val _searchQuery = MutableStateFlow("")
    private val _showOnlyBookmarked = MutableStateFlow(false)
    private val _overlayStack = MutableStateFlow<List<OverlayScreen>>(emptyList())
    private val _focusedFoodId = MutableStateFlow<String?>(null)
    private val _safetySubSection = MutableStateFlow(0)
    private val _trackSubSection = MutableStateFlow(0)
    private val _timer = MutableStateFlow(TimerState())
    private val _productCategoryFilter = MutableStateFlow("All")
    private val _showOnlyNeededProducts = MutableStateFlow(false)
    private val _lastTimerSavedMessage = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            trackerRepository.ensureSeeded()
        }
        viewModelScope.launch {
            while (true) {
                delay(500L)
                val current = _timer.value
                if (current.isRunning) {
                    val totalMs = current.accumulatedMillis + (System.currentTimeMillis() - current.startedAtMillis)
                    val sec = (totalMs / 1000L).coerceAtLeast(0L)
                    if (current.isCountdown && sec >= current.countdownTargetSec) {
                        _timer.value = current.copy(
                            isRunning = false,
                            accumulatedMillis = current.countdownTargetSec * 1000L,
                            displayElapsedSec = current.countdownTargetSec.toLong(),
                        )
                    } else {
                        _timer.value = current.copy(displayElapsedSec = sec)
                    }
                }
            }
        }
    }

    private data class NavSlice(
        val tab: MainTab,
        val overlayStack: List<OverlayScreen>,
        val showOnlyBookmarked: Boolean,
        val safetySubSection: Int,
        val trackSubSection: Int,
    )

    private data class FilterSlice(
        val foodFilter: FoodCategory,
        val foodQuery: String,
        val searchQuery: String,
        val focusedFoodId: String?,
        val productCategory: String,
        val onlyNeededProducts: Boolean,
    )

    private data class TrackerSlice(
        val timer: TimerState,
        val logs: List<CareLogEntity>,
        val reminders: List<ReminderEntity>,
        val products: List<ProductItemEntity>,
        val savedMessage: String?,
    )

    private val navFlow = combine(
        _activeTab,
        _overlayStack,
        _showOnlyBookmarked,
        _safetySubSection,
        _trackSubSection,
    ) { tab, stack, bookmarked, safetySub, trackSub ->
        NavSlice(tab, stack, bookmarked, safetySub, trackSub)
    }

    private val filterFlow = combine(
        combine(_foodFilter, _foodQuery, _searchQuery, _focusedFoodId) { f, fq, sq, ff ->
            listOf(f, fq, sq, ff)
        },
        _productCategoryFilter,
        _showOnlyNeededProducts,
    ) { base, prodCat, onlyNeeded ->
        FilterSlice(
            foodFilter = base[0] as FoodCategory,
            foodQuery = base[1] as String,
            searchQuery = base[2] as String,
            focusedFoodId = base[3] as String?,
            productCategory = prodCat,
            onlyNeededProducts = onlyNeeded,
        )
    }

    private val trackerFlow = combine(
        _timer,
        trackerRepository.allLogs,
        trackerRepository.allReminders,
        trackerRepository.allProducts,
        _lastTimerSavedMessage,
    ) { timer, logs, reminders, products, savedMsg ->
        TrackerSlice(timer, logs, reminders, products, savedMsg)
    }

    val uiState: StateFlow<LittleSproutUiState> = combine(
        prefsRepository.prefsFlow,
        navFlow,
        filterFlow,
        trackerFlow,
    ) { prefs: UserPrefs, nav: NavSlice, filters: FilterSlice, tracker: TrackerSlice ->
        LittleSproutUiState(
            activeTab = nav.tab,
            selectedMonth = prefs.selectedMonth,
            foodFilter = filters.foodFilter,
            foodQuery = filters.foodQuery,
            searchQuery = filters.searchQuery,
            showOnlyBookmarked = nav.showOnlyBookmarked,
            bookmarkedGuideIds = prefs.bookmarkedGuideIds,
            checkedMilestoneIds = prefs.checkedMilestoneIds,
            triedFoodIds = prefs.triedFoodIds,
            checkedSafetyIds = prefs.checkedSafetyIds,
            useDarkThemeOverride = prefs.useDarkThemeOverride,
            overlayStack = nav.overlayStack,
            focusedFoodId = filters.focusedFoodId,
            safetySubSection = nav.safetySubSection,
            trackSubSection = nav.trackSubSection,
            timer = tracker.timer,
            careLogs = tracker.logs,
            reminders = tracker.reminders,
            products = tracker.products,
            productCategoryFilter = filters.productCategory,
            showOnlyNeededProducts = filters.onlyNeededProducts,
            lastTimerSavedMessage = tracker.savedMessage,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LittleSproutUiState(),
    )

    private val _searchResults = MutableStateFlow<List<SearchResult>>(emptyList())
    val searchResults: StateFlow<List<SearchResult>> = _searchResults.asStateFlow()

    // Navigation & Preferences
    fun selectTab(tab: MainTab) { _activeTab.value = tab }

    fun selectMonth(month: Int) {
        viewModelScope.launch { prefsRepository.setSelectedMonth(month) }
    }

    fun selectMonthAndOpen(month: Int) {
        selectMonth(month)
        _activeTab.value = MainTab.MONTHS
    }

    fun openCareSubSection(index: Int) {
        _safetySubSection.value = index
        _activeTab.value = MainTab.SAFETY
    }

    fun openTrackSubSection(index: Int) {
        _trackSubSection.value = index
        _activeTab.value = MainTab.TRACK
    }

    fun toggleBookmark(guideId: String) {
        viewModelScope.launch { prefsRepository.toggleBookmark(guideId) }
    }

    fun toggleMilestone(milestoneId: String) {
        viewModelScope.launch { prefsRepository.toggleMilestone(milestoneId) }
    }

    fun toggleTriedFood(foodId: String) {
        viewModelScope.launch { prefsRepository.toggleTriedFood(foodId) }
    }

    fun toggleSafetyItem(safetyId: String) {
        viewModelScope.launch { prefsRepository.toggleSafetyItem(safetyId) }
    }

    fun cycleThemeOverride(currentIsDark: Boolean) {
        viewModelScope.launch { prefsRepository.setDarkThemeOverride(!currentIsDark) }
    }

    fun setFoodFilter(filter: FoodCategory) { _foodFilter.value = filter }
    fun setFoodQuery(query: String) { _foodQuery.value = query }
    fun setShowOnlyBookmarked(only: Boolean) { _showOnlyBookmarked.value = only }
    fun setSafetySubSection(index: Int) { _safetySubSection.value = index }
    fun setTrackSubSection(index: Int) { _trackSubSection.value = index }
    fun clearFocusedFood() { _focusedFoodId.value = null }

    fun setProductCategoryFilter(category: String) { _productCategoryFilter.value = category }
    fun setShowOnlyNeededProducts(only: Boolean) { _showOnlyNeededProducts.value = only }

    // Timer actions
    fun selectTimerKind(kind: TimerKind) {
        val current = _timer.value
        _timer.value = TimerState(
            kind = kind,
            isRunning = false,
            isCountdown = current.isCountdown,
            countdownTargetSec = kind.defaultPresetSec,
        )
    }

    fun setTimerCountdownMode(countdown: Boolean) {
        val current = _timer.value
        _timer.value = current.copy(
            isRunning = false,
            isCountdown = countdown,
            accumulatedMillis = 0L,
            displayElapsedSec = 0L,
        )
    }

    fun applyTimerPresetMinutes(minutes: Int) {
        val current = _timer.value
        _timer.value = current.copy(
            isRunning = false,
            isCountdown = true,
            countdownTargetSec = minutes * 60,
            accumulatedMillis = 0L,
            displayElapsedSec = 0L,
        )
    }

    fun toggleTimerRunning() {
        val current = _timer.value
        if (current.isRunning) {
            val total = current.accumulatedMillis + (System.currentTimeMillis() - current.startedAtMillis)
            _timer.value = current.copy(
                isRunning = false,
                accumulatedMillis = total,
                displayElapsedSec = total / 1000L,
            )
        } else {
            _timer.value = current.copy(
                isRunning = true,
                startedAtMillis = System.currentTimeMillis(),
            )
        }
    }

    fun resetTimer() {
        val current = _timer.value
        _timer.value = current.copy(
            isRunning = false,
            accumulatedMillis = 0L,
            startedAtMillis = 0L,
            displayElapsedSec = 0L,
        )
    }

    fun saveTimerToLog() {
        val current = _timer.value
        val sec = if (current.isRunning) {
            (current.accumulatedMillis + (System.currentTimeMillis() - current.startedAtMillis)) / 1000L
        } else {
            current.displayElapsedSec
        }
        if (sec <= 0L) return
        val mins = ((sec + 59) / 60).toInt().coerceAtLeast(1)
        val formattedDur = if (sec < 60) "${sec}s" else "${sec / 60}m ${sec % 60}s"

        viewModelScope.launch {
            trackerRepository.addLog(
                CareLogEntity(
                    type = current.kind.logType,
                    timestampMillis = System.currentTimeMillis(),
                    primaryValue = formattedDur,
                    secondaryValue = current.kind.label,
                    durationMinutes = mins,
                    notes = "Logged from live timer",
                )
            )
            _lastTimerSavedMessage.value = "Saved ${current.kind.label} ($formattedDur)"
            resetTimer()
            delay(3000L)
            _lastTimerSavedMessage.value = null
        }
    }

    // Logs (data collection)
    fun addCareLog(
        type: String,
        primaryValue: String,
        secondaryValue: String = "",
        durationMinutes: Int = 0,
        amountOz: Float = 0f,
        notes: String = "",
    ) {
        viewModelScope.launch {
            trackerRepository.addLog(
                CareLogEntity(
                    type = type,
                    timestampMillis = System.currentTimeMillis(),
                    primaryValue = primaryValue,
                    secondaryValue = secondaryValue,
                    durationMinutes = durationMinutes,
                    amountOz = amountOz,
                    notes = notes.trim(),
                )
            )
        }
    }

    fun deleteCareLog(id: Long) {
        viewModelScope.launch { trackerRepository.deleteLog(id) }
    }

    // Reminders
    fun addReminder(
        context: Context,
        title: String,
        category: String,
        hour: Int,
        minute: Int,
        repeatsDaily: Boolean,
        enableNow: Boolean,
    ) {
        viewModelScope.launch {
            val entity = ReminderEntity(
                title = title.trim(),
                category = category,
                hour = hour,
                minute = minute,
                repeatsDaily = repeatsDaily,
                isEnabled = enableNow,
            )
            val newId = trackerRepository.saveReminder(entity)
            if (enableNow) {
                ReminderScheduler.schedule(context, entity.copy(id = newId))
            }
        }
    }

    fun toggleReminder(context: Context, reminder: ReminderEntity, enabled: Boolean) {
        viewModelScope.launch {
            val updated = reminder.copy(isEnabled = enabled)
            trackerRepository.updateReminder(updated)
            if (enabled) {
                ReminderScheduler.schedule(context, updated)
            } else {
                ReminderScheduler.cancel(context, updated)
            }
        }
    }

    fun deleteReminder(context: Context, reminder: ReminderEntity) {
        viewModelScope.launch {
            ReminderScheduler.cancel(context, reminder)
            trackerRepository.deleteReminder(reminder.id)
        }
    }

    // Products needed checklist
    fun toggleProductOwned(item: ProductItemEntity) {
        viewModelScope.launch {
            trackerRepository.toggleProductOwned(item.id, item.isOwned)
        }
    }

    fun addCustomProduct(name: String, category: String, priority: String, reason: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            trackerRepository.addCustomProduct(name, category, priority, reason)
        }
    }

    fun deleteProduct(id: String) {
        viewModelScope.launch { trackerRepository.deleteProduct(id) }
    }

    // Overlays & Search
    fun openGuide(guideId: String) {
        _overlayStack.value = _overlayStack.value + OverlayScreen.GuideDetail(guideId)
    }

    fun openSearch() {
        if (_overlayStack.value.lastOrNull() !is OverlayScreen.Search) {
            _overlayStack.value = _overlayStack.value + OverlayScreen.Search
            runSearch(_searchQuery.value)
        }
    }

    fun openEmergencyGuide() {
        _overlayStack.value = _overlayStack.value + OverlayScreen.EmergencyGuide
    }

    fun popOverlay(): Boolean {
        val current = _overlayStack.value
        return if (current.isNotEmpty()) {
            _overlayStack.value = current.dropLast(1)
            true
        } else {
            false
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        runSearch(query)
    }

    fun handleSearchTarget(target: SearchTarget) {
        when (target) {
            is SearchTarget.OpenGuide -> {
                _overlayStack.value = listOf(OverlayScreen.GuideDetail(target.guideId))
            }
            is SearchTarget.OpenMonth -> {
                _overlayStack.value = emptyList()
                selectMonth(target.month)
                _activeTab.value = MainTab.MONTHS
            }
            is SearchTarget.OpenFood -> {
                _overlayStack.value = emptyList()
                _foodFilter.value = FoodCategory.ALL
                _foodQuery.value = ""
                _focusedFoodId.value = target.foodId
                _activeTab.value = MainTab.FEEDING
            }
            SearchTarget.OpenSafetyChecklist -> {
                _overlayStack.value = emptyList()
                _safetySubSection.value = 3
                _activeTab.value = MainTab.SAFETY
            }
            SearchTarget.OpenEmergencyGuide -> {
                _overlayStack.value = listOf(OverlayScreen.EmergencyGuide)
            }
            SearchTarget.OpenHomeRemedies -> {
                _overlayStack.value = emptyList()
                _safetySubSection.value = 1
                _activeTab.value = MainTab.SAFETY
            }
            SearchTarget.OpenProductsNeeded -> {
                _overlayStack.value = emptyList()
                _safetySubSection.value = 2
                _activeTab.value = MainTab.SAFETY
            }
            SearchTarget.OpenTracker -> {
                _overlayStack.value = emptyList()
                _trackSubSection.value = 0
                _activeTab.value = MainTab.TRACK
            }
        }
    }

    private fun runSearch(rawQuery: String) {
        val q = rawQuery.trim().lowercase()
        val results = mutableListOf<SearchResult>()

        if (q.isEmpty()) {
            results += SearchResult("q_emg", "Choking vs. Gagging & Infant Rescue", "Back blows, chest thrusts, and signs", "Emergency", SearchTarget.OpenEmergencyGuide)
            results += SearchResult("q_rem", "Home Remedies (10 Common Issues)", "Stuffy nose, teething, rash, gas, cough & more", "Remedies", SearchTarget.OpenHomeRemedies)
            results += SearchResult("q_trk", "Timers, Logs & Reminders", "Track feeds, naps, diapers, temperature & alarms", "Tracker", SearchTarget.OpenTracker)
            results += SearchResult("q_prd", "Products Needed Checklist", "30 essential 6–12m items + custom shopping list", "Products", SearchTarget.OpenProductsNeeded)
            results += CareGuidesData.allGuides.take(3).map {
                SearchResult(it.id, it.title, it.subtitle, it.category.title, SearchTarget.OpenGuide(it.id))
            }
            _searchResults.value = results
            return
        }

        if (listOf("timer", "track", "log", "remind", "alarm", "diary", "journal", "data", "diaper", "weight", "height")
                .any { q.contains(it) || it.contains(q) }
        ) {
            results += SearchResult(
                "trk_top",
                "Timers, Data Logs & Reminders",
                "Run live feed/sleep timers, log stats & schedule notifications",
                "Tracker",
                SearchTarget.OpenTracker,
            )
        }

        if (listOf("chok", "gag", "cpr", "fever", "sick", "emerg", "911", "temp", "red flag", "doctor")
                .any { q.contains(it) || it.contains(q) }
        ) {
            results += SearchResult(
                "emg_top",
                "Emergency & Fever Quick Guide",
                "Gagging vs. choking, infant rescue steps, fever chart & red flags",
                "Urgent Guide",
                SearchTarget.OpenEmergencyGuide,
            )
        }

        // Home Remedies
        HomeRemediesData.remedies.forEach { rem ->
            val hay = "${rem.condition} ${rem.summary} ${rem.safeRemedies.joinToString(" ")}".lowercase()
            if (hay.contains(q)) {
                results += SearchResult(
                    id = rem.id,
                    title = rem.condition,
                    subtitle = rem.summary,
                    badge = "Home Remedy",
                    target = SearchTarget.OpenHomeRemedies,
                )
            }
        }

        // Products Needed
        val matchedProducts = RecommendationsAndProductsData.starterProducts.filter {
            it.name.lowercase().contains(q) || it.category.lowercase().contains(q) || it.reason.lowercase().contains(q)
        }
        if (matchedProducts.isNotEmpty()) {
            results += SearchResult(
                id = "prod_hit",
                title = "Products Needed (${matchedProducts.size} matches)",
                subtitle = matchedProducts.first().name,
                badge = "Products",
                target = SearchTarget.OpenProductsNeeded,
            )
        }

        // Care Guides
        CareGuidesData.allGuides.forEach { guide ->
            val hay = buildString {
                append(guide.title).append(' ')
                append(guide.subtitle).append(' ')
                append(guide.category.title).append(' ')
                guide.keyTakeaways.forEach { append(it).append(' ') }
            }.lowercase()
            if (hay.contains(q)) {
                results += SearchResult(
                    id = guide.id,
                    title = guide.title,
                    subtitle = guide.subtitle,
                    badge = guide.category.title,
                    target = SearchTarget.OpenGuide(guide.id),
                )
            }
        }

        // Month guides
        MonthByMonthData.allMonths.forEach { m ->
            val hay = "${m.title} ${m.month} month ${m.tagline} ${m.summary} ${m.handlingFocus.joinToString(" ")}".lowercase()
            if (hay.contains(q)) {
                results += SearchResult(
                    id = "month_${m.month}",
                    title = "${m.month} Months — ${m.tagline}",
                    subtitle = "Wake window ${m.wakeWindow} · ${m.solidMeals}",
                    badge = "Month Guide",
                    target = SearchTarget.OpenMonth(m.month),
                )
            }
        }

        // Foods
        FeedingData.babyFoods.forEach { f ->
            val hay = "${f.name} ${f.category.label} ${f.keyNutrients} ${f.prep6to8Months} ${if (f.isTopAllergen) "allergen" else ""}".lowercase()
            if (hay.contains(q)) {
                results += SearchResult(
                    id = f.id,
                    title = f.name,
                    subtitle = "6–8m: ${f.prep6to8Months}",
                    badge = if (f.isTopAllergen) "Allergen" else "First Food",
                    target = SearchTarget.OpenFood(f.id),
                )
            }
        }

        val matchingSafety = SafetyHealthData.checklistItems.filter {
            it.title.lowercase().contains(q) || it.whyItMatters.lowercase().contains(q) || it.room.title.lowercase().contains(q)
        }
        if (matchingSafety.isNotEmpty()) {
            results += SearchResult(
                id = "safety_hit",
                title = "Baby-Proofing Checklist (${matchingSafety.size} matches)",
                subtitle = matchingSafety.first().title,
                badge = "Safety",
                target = SearchTarget.OpenSafetyChecklist,
            )
        }

        _searchResults.value = results.take(28)
    }

    class Factory(
        private val prefsRepository: PreferencesRepository,
        private val trackerRepository: CareTrackerRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LittleSproutViewModel(prefsRepository, trackerRepository) as T
        }
    }
}
