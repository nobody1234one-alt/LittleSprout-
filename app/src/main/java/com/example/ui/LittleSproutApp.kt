package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CareGuidesData
import com.example.data.MainTab
import com.example.ui.screens.ArticleDetailScreen
import com.example.ui.screens.EmergencyGuideScreen
import com.example.ui.screens.FeedingScreen
import com.example.ui.screens.HomeGuideScreen
import com.example.ui.screens.MonthsScreen
import com.example.ui.screens.SafetyCareScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.TrackScreen

private data class NavTabMeta(
    val tab: MainTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val primaryTabs = listOf(
    NavTabMeta(MainTab.HOME, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    NavTabMeta(MainTab.MONTHS, Icons.Rounded.CalendarMonth, Icons.Outlined.CalendarMonth),
    NavTabMeta(MainTab.FEEDING, Icons.Rounded.Restaurant, Icons.Outlined.Restaurant),
    NavTabMeta(MainTab.TRACK, Icons.Rounded.Timer, Icons.Outlined.Timer),
    NavTabMeta(MainTab.SAFETY, Icons.Rounded.HealthAndSafety, Icons.Outlined.HealthAndSafety),
)

@Composable
fun LittleSproutApp(
    viewModel: LittleSproutViewModel,
    isDarkTheme: Boolean,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val context = LocalContext.current

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        val mainContent: @Composable (PaddingValues) -> Unit = { innerPadding ->
            AnimatedContent(
                targetState = state.activeTab,
                transitionSpec = {
                    fadeIn(tween(180)) togetherWith fadeOut(tween(140))
                },
                label = "main_tab_switch",
            ) { tab ->
                when (tab) {
                    MainTab.HOME -> HomeGuideScreen(
                        state = state,
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = { viewModel.cycleThemeOverride(isDarkTheme) },
                        onOpenSearch = { viewModel.openSearch() },
                        onSelectMonth = { viewModel.selectMonth(it) },
                        onOpenMonthTab = { viewModel.selectMonthAndOpen(it) },
                        onOpenGuide = { viewModel.openGuide(it) },
                        onToggleBookmark = { viewModel.toggleBookmark(it) },
                        onToggleOnlyBookmarked = { viewModel.setShowOnlyBookmarked(it) },
                        onOpenEmergencyGuide = { viewModel.openEmergencyGuide() },
                        onNavigateTab = { viewModel.selectTab(it) },
                        onOpenTrackSubSection = { viewModel.openTrackSubSection(it) },
                        onOpenCareSubSection = { viewModel.openCareSubSection(it) },
                        contentPadding = innerPadding,
                    )

                    MainTab.MONTHS -> MonthsScreen(
                        state = state,
                        onSelectMonth = { viewModel.selectMonth(it) },
                        onToggleMilestone = { viewModel.toggleMilestone(it) },
                        contentPadding = innerPadding,
                    )

                    MainTab.FEEDING -> FeedingScreen(
                        state = state,
                        onSetFilter = { viewModel.setFoodFilter(it) },
                        onSetQuery = { viewModel.setFoodQuery(it) },
                        onToggleTried = { viewModel.toggleTriedFood(it) },
                        onOpenGuide = { viewModel.openGuide(it) },
                        onClearFocusedFood = { viewModel.clearFocusedFood() },
                        contentPadding = innerPadding,
                    )

                    MainTab.TRACK -> TrackScreen(
                        state = state,
                        onSelectSubSection = { viewModel.setTrackSubSection(it) },
                        onSelectTimerKind = { viewModel.selectTimerKind(it) },
                        onSetCountdownMode = { viewModel.setTimerCountdownMode(it) },
                        onApplyPresetMinutes = { viewModel.applyTimerPresetMinutes(it) },
                        onToggleTimerRunning = { viewModel.toggleTimerRunning() },
                        onResetTimer = { viewModel.resetTimer() },
                        onSaveTimerToLog = { viewModel.saveTimerToLog() },
                        onAddLog = { type, primary, secondary, mins, oz, notes ->
                            viewModel.addCareLog(type, primary, secondary, mins, oz, notes)
                        },
                        onDeleteLog = { viewModel.deleteCareLog(it) },
                        onAddReminder = { title, category, hour, minute, repeats, enableNow ->
                            viewModel.addReminder(context, title, category, hour, minute, repeats, enableNow)
                        },
                        onToggleReminder = { rem, enabled ->
                            viewModel.toggleReminder(context, rem, enabled)
                        },
                        onDeleteReminder = { rem ->
                            viewModel.deleteReminder(context, rem)
                        },
                        contentPadding = innerPadding,
                    )

                    MainTab.SAFETY -> SafetyCareScreen(
                        state = state,
                        onSelectSubSection = { viewModel.setSafetySubSection(it) },
                        onToggleSafetyItem = { viewModel.toggleSafetyItem(it) },
                        onOpenGuide = { viewModel.openGuide(it) },
                        onToggleBookmark = { viewModel.toggleBookmark(it) },
                        onOpenEmergencyGuide = { viewModel.openEmergencyGuide() },
                        onToggleProductOwned = { viewModel.toggleProductOwned(it) },
                        onAddCustomProduct = { name, cat, priority, reason ->
                            viewModel.addCustomProduct(name, cat, priority, reason)
                        },
                        onDeleteProduct = { viewModel.deleteProduct(it) },
                        onSetProductCategory = { viewModel.setProductCategoryFilter(it) },
                        onToggleOnlyNeededProducts = {
                            viewModel.setShowOnlyNeededProducts(!state.showOnlyNeededProducts)
                        },
                        contentPadding = innerPadding,
                    )
                }
            }
        }

        if (useRail) {
            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
            ) { innerPadding ->
                Row(modifier = Modifier.fillMaxSize()) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
                    ) {
                        primaryTabs.forEach { meta ->
                            val selected = state.activeTab == meta.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(meta.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                                        contentDescription = meta.tab.label,
                                    )
                                },
                                label = { Text(meta.tab.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag("nav_tab_${meta.tab.name.lowercase()}"),
                            )
                        }
                    }
                    mainContent(
                        PaddingValues(
                            top = innerPadding.calculateTopPadding(),
                            bottom = innerPadding.calculateBottomPadding(),
                        )
                    )
                }
            }
        } else {
            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 2.dp,
                    ) {
                        primaryTabs.forEach { meta ->
                            val selected = state.activeTab == meta.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(meta.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                                        contentDescription = meta.tab.label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = meta.tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag("nav_tab_${meta.tab.name.lowercase()}"),
                            )
                        }
                    }
                },
            ) { innerPadding ->
                mainContent(innerPadding)
            }
        }

        AnimatedContent(
            targetState = state.currentOverlay,
            transitionSpec = {
                (slideInHorizontally(tween(220)) { it / 4 } + fadeIn(tween(180))) togetherWith
                    (slideOutHorizontally(tween(180)) { it / 4 } + fadeOut(tween(140)))
            },
            label = "overlay_transition",
        ) { overlay ->
            when (overlay) {
                is OverlayScreen.GuideDetail -> {
                    val guide = CareGuidesData.byId(overlay.guideId)
                    if (guide != null) {
                        ArticleDetailScreen(
                            guide = guide,
                            isBookmarked = guide.id in state.bookmarkedGuideIds,
                            onToggleBookmark = { viewModel.toggleBookmark(guide.id) },
                            onBack = { viewModel.popOverlay() },
                        )
                    }
                }

                OverlayScreen.EmergencyGuide -> {
                    EmergencyGuideScreen(onBack = { viewModel.popOverlay() })
                }

                OverlayScreen.Search -> {
                    SearchScreen(
                        query = state.searchQuery,
                        results = searchResults,
                        onQueryChange = { viewModel.updateSearchQuery(it) },
                        onSelectResult = { viewModel.handleSearchTarget(it) },
                        onBack = { viewModel.popOverlay() },
                    )
                }

                null -> Unit
            }
        }
    }
}
