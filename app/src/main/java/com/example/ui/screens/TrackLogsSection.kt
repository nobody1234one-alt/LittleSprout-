package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.BabyChangingStation
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalDining
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.local.CareLogEntity
import com.example.ui.components.MetricBadge
import com.example.ui.theme.LocalExtendedColors
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun TrackLogsSection(
    logs: List<CareLogEntity>,
    onAddLog: (type: String, primary: String, secondary: String, durationMin: Int, amountOz: Float, notes: String) -> Unit,
    onDeleteLog: (Long) -> Unit,
    bottomPadding: Dp,
) {
    var activeDialogType by remember { mutableStateOf<String?>(null) }
    val ext = LocalExtendedColors.current

    val startOfToday = remember {
        Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    val todayLogs = remember(logs, startOfToday) { logs.filter { it.timestampMillis >= startOfToday } }
    val todayFeeds = todayLogs.count { it.type == "FEED" }
    val todayDiapers = todayLogs.count { it.type == "DIAPER" }
    val todaySleepMins = todayLogs.filter { it.type == "SLEEP" }.sumOf { it.durationMinutes }
    val latestTemp = remember(logs) { logs.firstOrNull { it.type == "HEALTH" }?.primaryValue ?: "—" }

    // Build 7-day trend counts for Canvas bar chart
    val sevenDayBuckets = remember(logs) {
        val dayFormat = SimpleDateFormat("EEE", Locale.getDefault())
        val nowCal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        (6 downTo 0).map { daysAgo ->
            val cal = (nowCal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -daysAgo) }
            val start = cal.timeInMillis
            val end = start + 86_400_000L
            val count = logs.count { it.timestampMillis in start until end }
            dayFormat.format(Date(start)).take(3) to count
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Quick Add Action Chips
        item(key = "quick_add") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val actions = listOf(
                    Triple("FEED", "Log Feed", Icons.Rounded.LocalDining),
                    Triple("SLEEP", "Log Sleep", Icons.Rounded.Bedtime),
                    Triple("DIAPER", "Log Diaper", Icons.Rounded.BabyChangingStation),
                    Triple("HEALTH", "Log Temp", Icons.Rounded.Thermostat),
                    Triple("GROWTH", "Log Growth", Icons.Rounded.MonitorWeight),
                )
                items(actions, key = { it.first }) { (type, label, icon) ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("quick_log_${type.lowercase()}")
                            .clickable { activeDialogType = type },
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 14.dp),
                        ) {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(label, style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }

        // Today Summary Grid
        item(key = "today_summary") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricBadge(
                        label = "Feeds Today",
                        value = "$todayFeeds",
                        icon = Icons.Rounded.LocalDining,
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f),
                    )
                    MetricBadge(
                        label = "Sleep Today",
                        value = if (todaySleepMins >= 60) "${todaySleepMins / 60}h ${todaySleepMins % 60}m" else "${todaySleepMins}m",
                        icon = Icons.Rounded.Bedtime,
                        containerColor = ext.skyTint,
                        contentColor = ext.skyText,
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricBadge(
                        label = "Diapers Today",
                        value = "$todayDiapers",
                        icon = Icons.Rounded.BabyChangingStation,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1f),
                    )
                    MetricBadge(
                        label = "Latest Temp",
                        value = latestTemp,
                        icon = Icons.Rounded.Thermostat,
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // 7-day trend bar chart (Jetpack Compose Canvas)
        item(key = "trend_chart") {
            val barColor = MaterialTheme.colorScheme.primary
            val trackColor = MaterialTheme.colorScheme.surfaceVariant
            val maxVal = (sevenDayBuckets.maxOfOrNull { it.second } ?: 1).coerceAtLeast(1)

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "7-Day Logged Entries",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "Track feeding, sleep, diaper & wellness consistency",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(14.dp))
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                    ) {
                        val slotWidth = size.width / sevenDayBuckets.size
                        val barWidth = slotWidth * 0.48f
                        sevenDayBuckets.forEachIndexed { idx, (_, count) ->
                            val x = idx * slotWidth + (slotWidth - barWidth) / 2f
                            drawRoundRect(
                                color = trackColor,
                                topLeft = Offset(x, 0f),
                                size = Size(barWidth, size.height),
                                cornerRadius = CornerRadius(12f, 12f),
                            )
                            val frac = count.toFloat() / maxVal.toFloat()
                            val barH = size.height * frac
                            if (barH > 0f) {
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, size.height - barH),
                                    size = Size(barWidth, barH),
                                    cornerRadius = CornerRadius(12f, 12f),
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        sevenDayBuckets.forEach { (day, count) ->
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(day, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("$count", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
        }

        // History Timeline
        item(key = "history_hdr") {
            Text(
                text = "Recent Logs (${logs.size})",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        if (logs.isEmpty()) {
            item(key = "empty_logs") {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(32.dp),
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("No logs recorded yet", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Tap a quick-log chip above or save a live timer session to start collecting baby's daily patterns.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            items(logs.take(50), key = { it.id }) { log ->
                CareLogRowCard(log = log, onDelete = { onDeleteLog(log.id) })
            }
        }
    }

    val dialogType = activeDialogType
    if (dialogType != null) {
        AddCareLogDialog(
            type = dialogType,
            onDismiss = { activeDialogType = null },
            onSave = { primary, secondary, mins, oz, notes ->
                onAddLog(dialogType, primary, secondary, mins, oz, notes)
                activeDialogType = null
            },
        )
    }
}

@Composable
private fun CareLogRowCard(log: CareLogEntity, onDelete: () -> Unit) {
    val timeStr = remember(log.timestampMillis) {
        SimpleDateFormat("MMM d · h:mm a", Locale.getDefault()).format(Date(log.timestampMillis))
    }
    val icon = when (log.type) {
        "FEED" -> Icons.Rounded.LocalDining
        "SLEEP" -> Icons.Rounded.Bedtime
        "DIAPER" -> Icons.Rounded.BabyChangingStation
        "HEALTH" -> Icons.Rounded.Thermostat
        else -> Icons.Rounded.MonitorWeight
    }
    val badgeBg = when (log.type) {
        "FEED" -> MaterialTheme.colorScheme.secondaryContainer
        "SLEEP" -> LocalExtendedColors.current.skyTint
        "DIAPER" -> MaterialTheme.colorScheme.primaryContainer
        "HEALTH" -> MaterialTheme.colorScheme.errorContainer
        else -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val badgeFg = when (log.type) {
        "FEED" -> MaterialTheme.colorScheme.onSecondaryContainer
        "SLEEP" -> LocalExtendedColors.current.skyText
        "DIAPER" -> MaterialTheme.colorScheme.onPrimaryContainer
        "HEALTH" -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.onTertiaryContainer
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(badgeBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = badgeFg, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = buildString {
                        append(log.primaryValue)
                        if (log.secondaryValue.isNotBlank()) append(" · ${log.secondaryValue}")
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = timeStr,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (log.notes.isNotBlank()) {
                    Text(
                        text = log.notes,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("delete_log_${log.id}"),
            ) {
                Icon(
                    Icons.Rounded.DeleteOutline,
                    contentDescription = "Delete log",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun AddCareLogDialog(
    type: String,
    onDismiss: () -> Unit,
    onSave: (primary: String, secondary: String, mins: Int, oz: Float, notes: String) -> Unit,
) {
    val (title, primaryLabel, defaultPrimary, secondaryOptions) = when (type) {
        "FEED" -> Quad("Log Feeding", "Amount (e.g. 5 oz or 1 bowl)", "5 oz", listOf("Bottle", "Breast L", "Breast R", "Solids"))
        "SLEEP" -> Quad("Log Sleep / Nap", "Duration in minutes", "60", listOf("Nap", "Night Sleep", "Catnap"))
        "DIAPER" -> Quad("Log Diaper", "Type", "Wet", listOf("Wet", "Dirty", "Both"))
        "HEALTH" -> Quad("Log Temperature / Wellness", "Temp (°F) or Symptom", "98.6°F", listOf("Normal", "Fever", "Medicine", "Teething"))
        else -> Quad("Log Growth / Activity", "Measurement (e.g. 18.5 lb)", "18.5 lb", listOf("Weight", "Length", "Head", "Tummy Time"))
    }

    var primaryText by remember { mutableStateOf(defaultPrimary) }
    var selectedSecondary by remember { mutableStateOf(secondaryOptions.first()) }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, style = MaterialTheme.typography.headlineSmall) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(secondaryOptions) { opt ->
                        val selected = selectedSecondary == opt
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .height(40.dp)
                                .clickable {
                                    selectedSecondary = opt
                                    if (type == "DIAPER") primaryText = opt
                                },
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 12.dp)) {
                                Text(
                                    opt,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
                OutlinedTextField(
                    value = primaryText,
                    onValueChange = { primaryText = it },
                    label = { Text(primaryLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (optional)") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val trimmed = primaryText.trim().ifEmpty { selectedSecondary }
                    val numVal = trimmed.filter { it.isDigit() || it == '.' }.toFloatOrNull() ?: 0f
                    val displayPrimary = if (type == "SLEEP" && !trimmed.contains("m", true)) "${trimmed} min" else trimmed
                    onSave(
                        displayPrimary,
                        selectedSecondary,
                        if (type == "SLEEP") numVal.toInt() else 0,
                        if (type == "FEED") numVal else 0f,
                        notes,
                    )
                },
                modifier = Modifier.testTag("dialog_save_log_button"),
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
    )
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
