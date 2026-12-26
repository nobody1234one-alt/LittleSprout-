package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BabyFood
import com.example.data.FeedingData
import com.example.data.FoodCategory
import com.example.ui.LittleSproutUiState
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.components.EditorialPill
import com.example.ui.components.MedicalDisclaimerFooter
import com.example.ui.components.SectionHeader
import com.example.ui.theme.LocalExtendedColors

@Composable
fun FeedingScreen(
    state: LittleSproutUiState,
    onSetFilter: (FoodCategory) -> Unit,
    onSetQuery: (String) -> Unit,
    onToggleTried: (String) -> Unit,
    onOpenGuide: (String) -> Unit,
    onClearFocusedFood: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val ext = LocalExtendedColors.current
    val listState = rememberLazyListState()
    var expandedFoodId by remember { mutableStateOf<String?>(null) }

    val filteredFoods = remember(state.foodFilter, state.foodQuery) {
        FeedingData.babyFoods.filter { food ->
            val matchCat = when (state.foodFilter) {
                FoodCategory.ALL -> true
                FoodCategory.ALLERGEN -> food.isTopAllergen
                else -> food.category == state.foodFilter
            }
            val q = state.foodQuery.trim().lowercase()
            val matchQuery = q.isEmpty() ||
                food.name.lowercase().contains(q) ||
                food.keyNutrients.lowercase().contains(q) ||
                food.prep6to8Months.lowercase().contains(q) ||
                food.prep9to12Months.lowercase().contains(q)
            matchCat && matchQuery
        }
    }

    LaunchedEffect(state.focusedFoodId) {
        val targetId = state.focusedFoodId ?: return@LaunchedEffect
        expandedFoodId = targetId
        val foodIdx = filteredFoods.indexOfFirst { it.id == targetId }
        if (foodIdx >= 0) {
            listState.animateScrollToItem(index = (foodIdx + 6).coerceAtLeast(0))
        }
        onClearFocusedFood()
    }

    val totalFoods = FeedingData.babyFoods.size
    val triedCount = remember(state.triedFoodIds) {
        FeedingData.babyFoods.count { it.id in state.triedFoodIds }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = contentPadding.calculateTopPadding() + 12.dp,
                bottom = contentPadding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item(key = "title") {
                Column {
                    Text(
                        text = "Solids & Feeding",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "Safe textures, first foods, allergens & milk balance",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // Hero food illustration card
            item(key = "hero") {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenGuide("g_solids_mastery") },
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        AsyncDrawableImage(
                            resId = R.drawable.img_guide_feeding_1798248441440,
                            contentDescription = "Wholesome baby first foods arranged on linen",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f),
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        0.2f to Color.Transparent,
                                        1.0f to Color(0xFF231F1A).copy(alpha = 0.78f),
                                    )
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                        ) {
                            EditorialPill(
                                text = "Mealtime Progress · $triedCount/$totalFoods tried",
                                containerColor = Color(0xFFFAF6F0).copy(alpha = 0.94f),
                                contentColor = Color(0xFF231F1A),
                                icon = Icons.Rounded.Restaurant,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Starting Solids Without Stress",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFFFAF6F0),
                            )
                            Text(
                                text = "Tap for 90-90-90 high-chair posture & self-feeding steps",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFFAF6F0).copy(alpha = 0.88f),
                            )
                        }
                    }
                }
            }

            // Tried Foods Progress Strip
            item(key = "progress") {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "First Foods Explorer",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                            Text(
                                text = "$triedCount of $totalFoods tasted",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { if (totalFoods == 0) 0f else triedCount.toFloat() / totalFoods },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(RoundedCornerShape(50)),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.12f),
                        )
                    }
                }
            }

            // Readiness & Texture Progression Timeline
            item(key = "textures") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Texture Progression (6–12 Months)",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(Modifier.height(10.dp))
                        FeedingData.textureStages.forEachIndexed { idx, (age, title, desc) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = if (idx == FeedingData.textureStages.lastIndex) 0.dp else 12.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                EditorialPill(
                                    text = age,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.width(88.dp),
                                )
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = desc,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Food Search & Filter Chips
            item(key = "food_directory_header") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "Safe First Foods Directory",
                        subtitle = "Tap any food for 6–8m & 9–12m prep cuts",
                    )
                    OutlinedTextField(
                        value = state.foodQuery,
                        onValueChange = onSetQuery,
                        placeholder = { Text("Search foods, nutrients, allergens…") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (state.foodQuery.isNotEmpty()) {
                                IconButton(onClick = { onSetQuery("") }) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(50),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("food_search_input"),
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(FoodCategory.entries, key = { it.name }) { cat ->
                            val selected = cat == state.foodFilter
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
                                    .testTag("food_filter_${cat.name.lowercase()}")
                                    .clickable { onSetFilter(cat) },
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 14.dp),
                                ) {
                                    Text(
                                        text = cat.label,
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Filtered Food Cards
            if (filteredFoods.isEmpty()) {
                item(key = "no_foods") {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("No foods match that search.", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Try clearing the filter or searching 'iron', 'avocado', or 'egg'.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                items(filteredFoods, key = { it.id }) { food ->
                    FoodPrepCard(
                        food = food,
                        isTried = food.id in state.triedFoodIds,
                        isExpanded = expandedFoodId == food.id,
                        onExpandToggle = {
                            expandedFoodId = if (expandedFoodId == food.id) null else food.id
                        },
                        onToggleTried = { onToggleTried(food.id) },
                    )
                }
            }

            // Milk & Water Guide
            item(key = "milk_water") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = ext.skyTint,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.WaterDrop,
                                contentDescription = null,
                                tint = ext.skyText,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Milk & Water Balance",
                                style = MaterialTheme.typography.titleLarge,
                                color = ext.skyText,
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        FeedingData.waterAndMilkGuide.forEachIndexed { idx, (age, note) ->
                            Column(
                                modifier = Modifier.padding(bottom = if (idx == FeedingData.waterAndMilkGuide.lastIndex) 0.dp else 10.dp)
                            ) {
                                Text(
                                    text = age,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.skyText,
                                )
                                Text(
                                    text = note,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ext.skyText.copy(alpha = 0.88f),
                                )
                            }
                        }
                    }
                }
            }

            // Top Allergen Intro Rules
            item(key = "allergens") {
                BulletSectionCard(
                    title = "Top 9 Allergen Protocol",
                    icon = Icons.Rounded.Shield,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    items = FeedingData.allergenProtocol,
                )
            }

            // Readiness Signs
            item(key = "readiness") {
                BulletSectionCard(
                    title = "Signs Baby Is Ready for Solids",
                    icon = Icons.Rounded.Info,
                    accentColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                    items = FeedingData.readinessSigns,
                )
            }

            // Foods to Avoid Under 12 Months
            item(key = "avoid") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Block,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Foods to Skip Under 12 Months",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        FeedingData.avoidUnder12Months.forEachIndexed { idx, avoid ->
                            Column(
                                modifier = Modifier.padding(vertical = 8.dp),
                            ) {
                                Text(
                                    text = avoid.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.error,
                                )
                                Text(
                                    text = avoid.reason,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = "Instead: ${avoid.safeAlternative}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            if (idx < FeedingData.avoidUnder12Months.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.error.copy(alpha = 0.16f))
                            }
                        }
                    }
                }
            }

            item(key = "disclaimer") {
                MedicalDisclaimerFooter()
            }
        }
    }
}

@Composable
private fun FoodPrepCard(
    food: BabyFood,
    isTried: Boolean,
    isExpanded: Boolean,
    onExpandToggle: () -> Unit,
    onToggleTried: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            width = 1.dp,
            color = if (isTried) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant,
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("food_card_${food.id}")
            .clickable(onClick = onExpandToggle),
    ) {
        Column(modifier = Modifier.padding(start = 6.dp, end = 12.dp, top = 8.dp, bottom = 8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                IconButton(
                    onClick = onToggleTried,
                    modifier = Modifier.testTag("food_tried_${food.id}"),
                ) {
                    Icon(
                        imageVector = if (isTried) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (isTried) "Marked tried" else "Mark tried",
                        tint = if (isTried) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(24.dp),
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = food.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        if (food.isTopAllergen) {
                            EditorialPill(
                                text = "Allergen",
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                            )
                        }
                    }
                    Text(
                        text = "${food.startMonth}m+ · ${food.keyNutrients}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse prep notes" else "Expand prep notes",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 48.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    PrepBand("6–8 Months Prep", food.prep6to8Months, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                    PrepBand("9–12 Months Prep", food.prep9to12Months, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        Text(
                            text = "Safety note: ${food.safetyNote}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrepBand(label: String, text: String, bg: Color, fg: Color) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg.copy(alpha = 0.65f),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}
