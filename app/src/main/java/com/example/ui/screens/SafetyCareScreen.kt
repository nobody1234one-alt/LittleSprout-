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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Vaccines
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CareGuidesData
import com.example.data.HomeRemediesData
import com.example.data.SafetyHealthData
import com.example.data.SafetyRoom
import com.example.data.local.ProductItemEntity
import com.example.ui.LittleSproutUiState
import com.example.ui.components.EditorialPill
import com.example.ui.components.MedicalDisclaimerFooter
import com.example.ui.theme.LocalExtendedColors

@Composable
fun SafetyCareScreen(
    state: LittleSproutUiState,
    onSelectSubSection: (Int) -> Unit,
    onToggleSafetyItem: (String) -> Unit,
    onOpenGuide: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenEmergencyGuide: () -> Unit,
    onToggleProductOwned: (ProductItemEntity) -> Unit,
    onAddCustomProduct: (name: String, category: String, priority: String, reason: String) -> Unit,
    onDeleteProduct: (String) -> Unit,
    onSetProductCategory: (String) -> Unit,
    onToggleOnlyNeededProducts: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val subTabs = listOf("Care Library", "Home Remedies", "Products Needed", "Baby-Proof", "Health")
    var expandedRemedyId by remember { mutableStateOf<String?>(HomeRemediesData.remedies.first().id) }
    var showAddProductDialog by remember { mutableStateOf(false) }

    val filteredProducts = remember(state.products, state.productCategoryFilter, state.showOnlyNeededProducts) {
        state.products.filter { item ->
            val matchCat = state.productCategoryFilter == "All" || item.category == state.productCategoryFilter
            val matchNeeded = !state.showOnlyNeededProducts || !item.isOwned
            matchCat && matchNeeded
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(
                        top = contentPadding.calculateTopPadding() + 12.dp,
                        bottom = 8.dp,
                    ),
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "Care & Safety",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "Home remedies, instructions, products & baby-proofing",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(subTabs.indices.toList()) { idx ->
                        val label = subTabs[idx]
                        val selected = state.safetySubSection == idx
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
                                .testTag("safety_subtab_$idx")
                                .clickable { onSelectSubSection(idx) },
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 16.dp),
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelLarge,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = contentPadding.calculateBottomPadding() + 24.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "urgent_cta") {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.28f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("safety_emergency_card")
                            .clickable { onOpenEmergencyGuide() },
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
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
                                    imageVector = Icons.Rounded.Emergency,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Emergency Quick Guide",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                )
                                Text(
                                    text = "Gagging vs. choking, infant rescue steps & fever chart",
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

                when (state.safetySubSection) {
                    0 -> {
                        item(key = "care_instr_header") {
                            Text(
                                text = "Quick Care Instructions",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                        items(HomeRemediesData.careInstructions, key = { it.id }) { card ->
                            CareInstructionQuickCard(card)
                        }
                        item(key = "full_guides_header") {
                            Text(
                                text = "Full How-To Guides",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                        items(CareGuidesData.allGuides, key = { it.id }) { guide ->
                            GuideListCard(
                                guide = guide,
                                isBookmarked = guide.id in state.bookmarkedGuideIds,
                                onOpen = { onOpenGuide(guide.id) },
                                onToggleBookmark = { onToggleBookmark(guide.id) },
                            )
                        }
                    }

                    1 -> {
                        item(key = "remedy_intro") {
                            Column {
                                Text(
                                    text = "Gentle Home Remedies",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Text(
                                    text = "Safe non-medication comfort for common 6–12m issues, plus what to skip.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        items(HomeRemediesData.remedies, key = { it.id }) { rem ->
                            HomeRemedyCard(
                                remedy = rem,
                                expanded = expandedRemedyId == rem.id,
                                onToggle = {
                                    expandedRemedyId = if (expandedRemedyId == rem.id) null else rem.id
                                },
                            )
                        }
                    }

                    2 -> {
                        item(key = "products_header") {
                            ProductsChecklistHeader(
                                products = state.products,
                                categoryFilter = state.productCategoryFilter,
                                onlyNeeded = state.showOnlyNeededProducts,
                                onSelectCategory = onSetProductCategory,
                                onToggleOnlyNeeded = onToggleOnlyNeededProducts,
                                onOpenAddDialog = { showAddProductDialog = true },
                            )
                        }
                        items(filteredProducts, key = { it.id }) { prod ->
                            ProductChecklistRow(
                                item = prod,
                                onToggleOwned = { onToggleProductOwned(prod) },
                                onDeleteCustom = { onDeleteProduct(prod.id) },
                            )
                        }
                    }

                    3 -> {
                        item(key = "safety_progress_bar") {
                            val total = SafetyHealthData.checklistItems.size
                            val done = remember(state.checkedSafetyIds) {
                                SafetyHealthData.checklistItems.count { it.id in state.checkedSafetyIds }
                            }
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = "Baby-Proofing Progress",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        )
                                        EditorialPill(
                                            text = "$done / $total",
                                            containerColor = MaterialTheme.colorScheme.primary,
                                            contentColor = MaterialTheme.colorScheme.onPrimary,
                                        )
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    LinearProgressIndicator(
                                        progress = { if (total == 0) 0f else done.toFloat() / total },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(50)),
                                        color = MaterialTheme.colorScheme.primary,
                                        trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.14f),
                                    )
                                }
                            }
                        }

                        SafetyRoom.entries.forEach { room ->
                            val roomItems = SafetyHealthData.checklistItems.filter { it.room == room }
                            item(key = "room_${room.name}") {
                                Surface(
                                    shape = RoundedCornerShape(22.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Shield,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp),
                                            )
                                            Text(
                                                text = room.title,
                                                style = MaterialTheme.typography.titleLarge,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        roomItems.forEachIndexed { idx, item ->
                                            val checked = item.id in state.checkedSafetyIds
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(14.dp))
                                                    .testTag("safety_item_${item.id}")
                                                    .clickable { onToggleSafetyItem(item.id) }
                                                    .padding(vertical = 10.dp, horizontal = 4.dp),
                                                verticalAlignment = Alignment.Top,
                                            ) {
                                                Icon(
                                                    imageVector = if (checked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                                    contentDescription = if (checked) "Completed" else "Mark complete",
                                                    tint = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                                                    modifier = Modifier
                                                        .padding(top = 1.dp)
                                                        .size(24.dp),
                                                )
                                                Spacer(Modifier.width(10.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = item.title,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = FontWeight.SemiBold,
                                                        color = MaterialTheme.colorScheme.onSurface,
                                                    )
                                                    Text(
                                                        text = item.whyItMatters,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    )
                                                }
                                            }
                                            if (idx < roomItems.lastIndex) {
                                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    else -> {
                        item(key = "fever_table") {
                            Surface(
                                shape = RoundedCornerShape(22.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Temperature & Fever Guide",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "Rectal temperature is most accurate under age 1",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    SafetyHealthData.feverRows.forEachIndexed { idx, row ->
                                        Column(modifier = Modifier.padding(vertical = 8.dp)) {
                                            EditorialPill(
                                                text = row.label,
                                                containerColor = if (row.urgent) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer,
                                                contentColor = if (row.urgent) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onPrimaryContainer,
                                            )
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                text = row.tempRange,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                            Text(
                                                text = row.action,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                        if (idx < SafetyHealthData.feverRows.lastIndex) {
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                                        }
                                    }
                                }
                            }
                        }

                        item(key = "red_flags") {
                            BulletSectionCard(
                                title = "Call Pediatrician Immediately If…",
                                icon = Icons.Rounded.Warning,
                                accentColor = MaterialTheme.colorScheme.error,
                                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                                items = SafetyHealthData.urgentRedFlags,
                            )
                        }

                        items(SafetyHealthData.checkupSchedule, key = { it.monthLabel }) { checkup ->
                            val ext = LocalExtendedColors.current
                            Surface(
                                shape = RoundedCornerShape(22.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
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
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(CircleShape)
                                                .background(ext.skyTint),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Vaccines,
                                                contentDescription = null,
                                                tint = ext.skyText,
                                                modifier = Modifier.size(18.dp),
                                            )
                                        }
                                        Text(
                                            text = "${checkup.monthLabel} Well-Baby Visit",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                    Text("Typical Screenings", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                    checkup.screenings.forEach { line ->
                                        Text("• $line", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                    }
                                    Text("Common Immunizations (confirm with clinic)", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                                    checkup.typicalVaccines.forEach { line ->
                                        Text("• $line", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                    }
                                    Text("Great Questions to Ask", style = MaterialTheme.typography.labelMedium, color = ext.skyText)
                                    checkup.parentQuestions.forEach { line ->
                                        Text("• $line", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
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

    if (showAddProductDialog) {
        AddProductDialog(
            onDismiss = { showAddProductDialog = false },
            onAdd = { name, category, priority, reason ->
                onAddCustomProduct(name, category, priority, reason)
                showAddProductDialog = false
            },
        )
    }
}
