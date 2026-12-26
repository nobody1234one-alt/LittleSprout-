package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.ChildCare
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Toys
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CareGuide
import com.example.data.CareGuidesData
import com.example.data.GuideCategory
import com.example.data.MainTab
import com.example.data.MonthByMonthData
import com.example.data.RecommendationsAndProductsData
import com.example.data.SafetyHealthData
import com.example.ui.LittleSproutUiState
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.components.BookmarkIconButton
import com.example.ui.components.EditorialPill
import com.example.ui.components.MedicalDisclaimerFooter
import com.example.ui.components.MetricBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LocalExtendedColors

@Composable
fun HomeGuideScreen(
    state: LittleSproutUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onOpenSearch: () -> Unit,
    onSelectMonth: (Int) -> Unit,
    onOpenMonthTab: (Int) -> Unit,
    onOpenGuide: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleOnlyBookmarked: (Boolean) -> Unit,
    onOpenEmergencyGuide: () -> Unit,
    onNavigateTab: (MainTab) -> Unit,
    onOpenTrackSubSection: (Int) -> Unit,
    onOpenCareSubSection: (Int) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val ext = LocalExtendedColors.current
    val activeMonth = state.currentMonthGuide
    val completedSafety = remember(state.checkedSafetyIds) {
        SafetyHealthData.checklistItems.count { it.id in state.checkedSafetyIds }
    }
    val totalSafety = SafetyHealthData.checklistItems.size
    val checkedMilestonesThisMonth = remember(state.checkedMilestoneIds, activeMonth) {
        activeMonth.milestones.count { it.id in state.checkedMilestoneIds }
    }

    val visibleGuides = remember(state.showOnlyBookmarked, state.bookmarkedGuideIds) {
        if (state.showOnlyBookmarked) {
            CareGuidesData.allGuides.filter { it.id in state.bookmarkedGuideIds }
        } else {
            CareGuidesData.allGuides
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = contentPadding.calculateTopPadding() + 8.dp,
                bottom = contentPadding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Top Brand Bar
            item(key = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "LittleSprout",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = "Baby Care Handbook · 6 to 12 Months",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onOpenSearch,
                            modifier = Modifier.testTag("home_search_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search handbook",
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.testTag("home_theme_toggle"),
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                contentDescription = "Toggle color theme",
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }
            }

            // Editorial Hero Banner Card with generated watercolor art
            item(key = "hero") {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    tonalElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_handling_card")
                        .clickable { onOpenGuide("g_handling_lifting") },
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        AsyncDrawableImage(
                            resId = R.drawable.img_hero_handbook_1798248441113,
                            contentDescription = "Smiling 8-month-old baby playing with wooden rings",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f),
                        )
                        // Soft warm cream gradient on the left so Fraunces title reads effortlessly
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0.0f to Color(0xFFFAF6F0).copy(alpha = 0.96f),
                                        0.48f to Color(0xFFFAF6F0).copy(alpha = 0.88f),
                                        0.76f to Color(0xFFFAF6F0).copy(alpha = 0.16f),
                                        1.0f to Color.Transparent,
                                    )
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .matchParentSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            EditorialPill(
                                text = "Essential Start",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                icon = Icons.Rounded.ChildCare,
                            )
                            Column(modifier = Modifier.fillMaxWidth(0.58f)) {
                                Text(
                                    text = "Calm, Confident Care",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFF231F1A),
                                    maxLines = 2,
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = "Safe holding, lifting, soothing & daily rhythms.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF4F483E),
                                    maxLines = 2,
                                )
                                Spacer(Modifier.height(10.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Read handling guide",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color(0xFF3A6351),
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = Color(0xFF3A6351),
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Search Pill
            item(key = "search_bar") {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("home_search_pill")
                        .clickable { onOpenSearch() },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = "Search feeding, sleep, fever, teething, play…",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            // Emergency Quick Action Strip (high-contrast calm coral)
            item(key = "emergency_strip") {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.25f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_emergency_banner")
                        .clickable { onOpenEmergencyGuide() },
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.error.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MedicalServices,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Choking, Fever & Red Flags",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                            )
                            Text(
                                text = "Instant rescue steps & when to call the pediatrician",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.85f),
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open emergency guide",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            // Age-at-a-glance selector (6–12m)
            item(key = "age_selector") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SectionHeader(
                        title = "Baby's Age Snapshot",
                        subtitle = "Tailor rhythms & milestones from 6 to 12 months",
                        actionLabel = "Full guide",
                        onActionClick = { onOpenMonthTab(state.selectedMonth) },
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(MonthByMonthData.allMonths, key = { it.month }) { m ->
                            val selected = m.month == state.selectedMonth
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (selected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerLow
                                },
                                contentColor = if (selected) {
                                    MaterialTheme.colorScheme.onPrimary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                                border = if (selected) null else BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant,
                                ),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("home_month_chip_${m.month}")
                                    .clickable { onSelectMonth(m.month) },
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                ) {
                                    Text(
                                        text = "${m.month} mo",
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }
                        }
                    }

                    // At-a-glance 2x2 metrics for chosen month
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenMonthTab(activeMonth.month) },
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${activeMonth.title} · ${activeMonth.tagline}",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = activeMonth.summary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                MetricBadge(
                                    label = "Wake Window",
                                    value = activeMonth.wakeWindow,
                                    icon = Icons.Rounded.Schedule,
                                    containerColor = ext.skyTint,
                                    contentColor = ext.skyText,
                                    modifier = Modifier.weight(1f),
                                )
                                MetricBadge(
                                    label = "Naps / Day",
                                    value = activeMonth.napsPerDay,
                                    icon = Icons.Rounded.Bedtime,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                MetricBadge(
                                    label = "Milk Goal",
                                    value = activeMonth.milkIntake,
                                    icon = Icons.Rounded.WaterDrop,
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.weight(1f),
                                )
                                MetricBadge(
                                    label = "Solid Meals",
                                    value = activeMonth.solidMeals,
                                    icon = Icons.Rounded.Restaurant,
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            // Milestone progress bar
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Text(
                                    text = "Milestones: $checkedMilestonesThisMonth/${activeMonth.milestones.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                LinearProgressIndicator(
                                    progress = {
                                        if (activeMonth.milestones.isEmpty()) 0f
                                        else checkedMilestonesThisMonth.toFloat() / activeMonth.milestones.size
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // Quick Tools Row: Timer / Logs / Home Remedies / Products Needed
            item(key = "quick_tools") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "Daily Tools",
                        subtitle = "Timers, logs, home remedies & shopping checklist",
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        QuickToolTile(
                            label = "Timer",
                            icon = Icons.Rounded.Timer,
                            tint = MaterialTheme.colorScheme.secondary,
                            bg = MaterialTheme.colorScheme.secondaryContainer,
                            onClick = { onOpenTrackSubSection(0) },
                            modifier = Modifier.weight(1f).testTag("home_quick_timer"),
                        )
                        QuickToolTile(
                            label = "Logs",
                            icon = Icons.Rounded.BarChart,
                            tint = ext.skyText,
                            bg = ext.skyTint,
                            onClick = { onOpenTrackSubSection(1) },
                            modifier = Modifier.weight(1f).testTag("home_quick_logs"),
                        )
                        QuickToolTile(
                            label = "Remedies",
                            icon = Icons.Rounded.Spa,
                            tint = MaterialTheme.colorScheme.primary,
                            bg = MaterialTheme.colorScheme.primaryContainer,
                            onClick = { onOpenCareSubSection(1) },
                            modifier = Modifier.weight(1f).testTag("home_quick_remedies"),
                        )
                        QuickToolTile(
                            label = "Products",
                            icon = Icons.Rounded.ShoppingBag,
                            tint = MaterialTheme.colorScheme.tertiary,
                            bg = MaterialTheme.colorScheme.tertiaryContainer,
                            onClick = { onOpenCareSubSection(2) },
                            modifier = Modifier.weight(1f).testTag("home_quick_products"),
                        )
                    }
                }
            }

            // Tailored Age Recommendations Card
            item(key = "age_recommendations") {
                val rec = remember(state.selectedMonth) {
                    RecommendationsAndProductsData.recommendationFor(state.selectedMonth)
                }
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = "Recommendations for ${rec.month} Months",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                            )
                        }
                        Text(
                            text = rec.focusHeadline,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                        )
                        RecLine("Food Pick", rec.topFoodPick)
                        RecLine("Top Play", rec.topActivity)
                        RecLine("Sleep Tip", rec.sleepAdjustment)
                        RecLine("Product Spotlight", rec.productSpotlight)
                        RecLine("For You", rec.parentSelfCare)
                    }
                }
            }

            // Visual Featured Trio (Solids / Sleep / Floor Play)
            item(key = "featured_chapters") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SectionHeader(
                        title = "Core Pillars",
                        subtitle = "Deep illustrated guides for everyday care",
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        item {
                            FeaturedVisualCard(
                                title = "First Solids",
                                subtitle = "21 foods, safe cuts & allergen guide",
                                imageRes = R.drawable.img_guide_feeding_1798248441440,
                                badge = "${state.triedFoodIds.size} tried",
                                onClick = { onNavigateTab(MainTab.FEEDING) },
                            )
                        }
                        item {
                            FeaturedVisualCard(
                                title = "Peaceful Sleep",
                                subtitle = "Schedules, crib safety & regressions",
                                imageRes = R.drawable.img_guide_sleep_1798248442122,
                                badge = "5 min read",
                                onClick = { onOpenGuide("g_sleep_foundations") },
                            )
                        }
                        item {
                            FeaturedVisualCard(
                                title = "Play & Motor Growth",
                                subtitle = "Crawling games & 'Yes Space' setup",
                                imageRes = R.drawable.img_guide_play_1798248442808,
                                badge = "4 min read",
                                onClick = { onOpenGuide("g_floor_play") },
                            )
                        }
                    }
                }
            }

            // Compact Safety Checklist Progress Card
            item(key = "safety_progress") {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_safety_card")
                        .clickable { onOpenCareSubSection(3) },
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.HealthAndSafety,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Home Baby-Proofing Checklist",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "$completedSafety of $totalSafety safety checks completed",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                            )
                            Spacer(Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { if (totalSafety == 0) 0f else completedSafety.toFloat() / totalSafety },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.12f),
                            )
                        }
                    }
                }
            }

            // Full Step-by-Step Care Guides Library with Bookmarks Filter
            item(key = "guides_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "How-To Care Guides",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "${CareGuidesData.allGuides.size} step-by-step illustrated tutorials",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (state.showOnlyBookmarked) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            1.dp,
                            if (state.showOnlyBookmarked) {
                                MaterialTheme.colorScheme.secondary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            },
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("home_bookmark_filter")
                            .clickable { onToggleOnlyBookmarked(!state.showOnlyBookmarked) },
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bookmark,
                                contentDescription = null,
                                tint = if (state.showOnlyBookmarked) {
                                    MaterialTheme.colorScheme.secondary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "Saved (${state.bookmarkedGuideIds.size})",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (state.showOnlyBookmarked) {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                            )
                        }
                    }
                }
            }

            if (visibleGuides.isEmpty()) {
                item(key = "empty_bookmarks") {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(32.dp),
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "No saved guides yet",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Tap the bookmark icon on any guide to keep it handy for late-night feeding or bath time.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                items(visibleGuides, key = { it.id }) { guide ->
                    GuideListCard(
                        guide = guide,
                        isBookmarked = guide.id in state.bookmarkedGuideIds,
                        onOpen = { onOpenGuide(guide.id) },
                        onToggleBookmark = { onToggleBookmark(guide.id) },
                    )
                }
            }

            item(key = "disclaimer") {
                MedicalDisclaimerFooter()
            }
        }
    }
}

@Composable
private fun FeaturedVisualCard(
    title: String,
    subtitle: String,
    imageRes: Int,
    badge: String,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .width(216.dp)
            .testTag("featured_${title.lowercase().replace(' ', '_')}")
            .clickable(onClick = onClick),
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth()) {
                AsyncDrawableImage(
                    resId = imageRes,
                    contentDescription = title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3f),
                )
                EditorialPill(
                    text = badge,
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                )
            }
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun GuideListCard(
    guide: CareGuide,
    isBookmarked: Boolean,
    onOpen: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val icon: ImageVector = categoryIcon(guide.category)
    val badgeBg = categoryTint(guide.category)
    val badgeFg = categoryTextTint(guide.category)

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("guide_card_${guide.id}")
            .clickable(onClick = onOpen),
    ) {
        Row(
            modifier = Modifier.padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = badgeFg,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = guide.category.title,
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeFg,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        text = "· ${guide.readMinutes} min",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.height(2.dp))
                Text(
                    text = guide.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = guide.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            BookmarkIconButton(
                isBookmarked = isBookmarked,
                onToggle = onToggleBookmark,
                testTag = "bookmark_${guide.id}",
            )
        }
    }
}

@Composable
fun categoryIcon(category: GuideCategory): ImageVector = when (category) {
    GuideCategory.HANDLING -> Icons.Rounded.ChildCare
    GuideCategory.SLEEP -> Icons.Rounded.Bedtime
    GuideCategory.DAILY_CARE -> Icons.Rounded.LocalDining
    GuideCategory.PLAY -> Icons.Rounded.Toys
    GuideCategory.HEALTH -> Icons.Rounded.MedicalServices
    GuideCategory.SAFETY -> Icons.Rounded.Shield
}

@Composable
fun categoryTint(category: GuideCategory): Color {
    val ext = LocalExtendedColors.current
    return when (category) {
        GuideCategory.HANDLING -> MaterialTheme.colorScheme.primaryContainer
        GuideCategory.SLEEP -> ext.skyTint
        GuideCategory.DAILY_CARE -> MaterialTheme.colorScheme.secondaryContainer
        GuideCategory.PLAY -> MaterialTheme.colorScheme.tertiaryContainer
        GuideCategory.HEALTH -> ext.berryTint
        GuideCategory.SAFETY -> MaterialTheme.colorScheme.surfaceVariant
    }
}

@Composable
fun categoryTextTint(category: GuideCategory): Color {
    val ext = LocalExtendedColors.current
    return when (category) {
        GuideCategory.HANDLING -> MaterialTheme.colorScheme.onPrimaryContainer
        GuideCategory.SLEEP -> ext.skyText
        GuideCategory.DAILY_CARE -> MaterialTheme.colorScheme.onSecondaryContainer
        GuideCategory.PLAY -> MaterialTheme.colorScheme.onTertiaryContainer
        GuideCategory.HEALTH -> ext.berryText
        GuideCategory.SAFETY -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

@Composable
private fun QuickToolTile(
    label: String,
    icon: ImageVector,
    tint: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = bg.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.2f)),
        modifier = modifier
            .height(82.dp)
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = tint,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun RecLine(label: String, value: String) {
    Row(verticalAlignment = Alignment.Top) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onTertiaryContainer,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(86.dp),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.92f),
            modifier = Modifier.weight(1f),
        )
    }
}

