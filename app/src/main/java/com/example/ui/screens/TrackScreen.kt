package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.rounded.BookmarkAdded
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ReminderEntity
import com.example.ui.LittleSproutUiState
import com.example.ui.TimerKind
import com.example.ui.TimerState
import com.example.ui.components.EditorialPill

@Composable
fun TrackScreen(
    state: LittleSproutUiState,
    onSelectSubSection: (Int) -> Unit,
    onSelectTimerKind: (TimerKind) -> Unit,
    onSetCountdownMode: (Boolean) -> Unit,
    onApplyPresetMinutes: (Int) -> Unit,
    onToggleTimerRunning: () -> Unit,
    onResetTimer: () -> Unit,
    onSaveTimerToLog: () -> Unit,
    onAddLog: (type: String, primary: String, secondary: String, durationMin: Int, amountOz: Float, notes: String) -> Unit,
    onDeleteLog: (Long) -> Unit,
    onAddReminder: (title: String, category: String, hour: Int, minute: Int, repeatsDaily: Boolean, enableNow: Boolean) -> Unit,
    onToggleReminder: (ReminderEntity, Boolean) -> Unit,
    onDeleteReminder: (ReminderEntity) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val subTabs = listOf("Timer", "Data Logs", "Reminders")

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
                        start = 16.dp,
                        end = 16.dp,
                        top = contentPadding.calculateTopPadding() + 12.dp,
                        bottom = 8.dp,
                    ),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Track & Remind",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "Saved locally on this device · private & offline",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    if (state.timer.isRunning) {
                        EditorialPill(
                            text = "LIVE",
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.secondary,
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    subTabs.forEachIndexed { idx, label ->
                        val selected = state.trackSubSection == idx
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
                                .weight(1f)
                                .height(48.dp)
                                .testTag("track_subtab_$idx")
                                .clickable { onSelectSubSection(idx) },
                        ) {
                            Box(contentAlignment = Alignment.Center) {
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

            when (state.trackSubSection) {
                0 -> TimerSection(
                    timer = state.timer,
                    savedMessage = state.lastTimerSavedMessage,
                    onSelectKind = onSelectTimerKind,
                    onSetCountdownMode = onSetCountdownMode,
                    onApplyPresetMinutes = onApplyPresetMinutes,
                    onToggleRunning = onToggleTimerRunning,
                    onReset = onResetTimer,
                    onSaveToLog = onSaveTimerToLog,
                    bottomPadding = contentPadding.calculateBottomPadding() + 24.dp,
                )

                1 -> TrackLogsSection(
                    logs = state.careLogs,
                    onAddLog = onAddLog,
                    onDeleteLog = onDeleteLog,
                    bottomPadding = contentPadding.calculateBottomPadding() + 24.dp,
                )

                else -> TrackRemindersSection(
                    reminders = state.reminders,
                    onAddReminder = onAddReminder,
                    onToggleReminder = onToggleReminder,
                    onDeleteReminder = onDeleteReminder,
                    bottomPadding = contentPadding.calculateBottomPadding() + 24.dp,
                )
            }
        }
    }
}

@Composable
private fun TimerSection(
    timer: TimerState,
    savedMessage: String?,
    onSelectKind: (TimerKind) -> Unit,
    onSetCountdownMode: (Boolean) -> Unit,
    onApplyPresetMinutes: (Int) -> Unit,
    onToggleRunning: () -> Unit,
    onReset: () -> Unit,
    onSaveToLog: () -> Unit,
    bottomPadding: androidx.compose.ui.unit.Dp,
) {
    val activeSec = if (timer.isCountdown) timer.remainingSec else timer.displayElapsedSec
    val sweepFraction = if (timer.isCountdown && timer.countdownTargetSec > 0) {
        (timer.remainingSec.toFloat() / timer.countdownTargetSec.toFloat()).coerceIn(0f, 1f)
    } else {
        ((timer.displayElapsedSec % 3600L).toFloat() / 3600f)
    }

    val ringTrackColor = MaterialTheme.colorScheme.surfaceVariant
    val ringActiveColor = when (timer.kind) {
        TimerKind.FEED_LEFT, TimerKind.FEED_RIGHT, TimerKind.BOTTLE -> MaterialTheme.colorScheme.secondary
        TimerKind.SLEEP -> MaterialTheme.colorScheme.primary
        TimerKind.TUMMY_TIME -> MaterialTheme.colorScheme.tertiary
        TimerKind.REMEDY_WAIT -> MaterialTheme.colorScheme.error
    }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomPadding),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(key = "kind_row") {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(TimerKind.entries, key = { it.name }) { kind ->
                    val selected = timer.kind == kind
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (selected) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            1.dp,
                            if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("timer_kind_${kind.name.lowercase()}")
                            .clickable { onSelectKind(kind) },
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp),
                        ) {
                            Text(
                                text = kind.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }
        }

        // Main circular dial card
        item(key = "dial") {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Mode toggle
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ModePill(
                            text = "Stopwatch",
                            selected = !timer.isCountdown,
                            onClick = { onSetCountdownMode(false) },
                            testTag = "timer_mode_stopwatch",
                        )
                        ModePill(
                            text = "Countdown",
                            selected = timer.isCountdown,
                            onClick = { onSetCountdownMode(true) },
                            testTag = "timer_mode_countdown",
                        )
                    }

                    Spacer(Modifier.height(22.dp))

                    Box(
                        modifier = Modifier.size(216.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 14.dp.toPx()
                            drawArc(
                                color = ringTrackColor,
                                startAngle = -90f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                            )
                            drawArc(
                                color = ringActiveColor,
                                startAngle = -90f,
                                sweepAngle = 360f * sweepFraction,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = timer.kind.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = formatTimerClock(activeSec),
                                style = MaterialTheme.typography.displayLarge.copy(
                                    fontSize = 40.sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = when {
                                    timer.isCountdown && timer.remainingSec == 0L && timer.displayElapsedSec > 0L -> "Time's up!"
                                    timer.isRunning -> "Running…"
                                    timer.displayElapsedSec > 0L -> "Paused"
                                    else -> "Ready"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = ringActiveColor,
                            )
                        }
                    }

                    Spacer(Modifier.height(22.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = onReset,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("timer_reset_button"),
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Reset")
                        }
                        Button(
                            onClick = onToggleRunning,
                            colors = ButtonDefaults.buttonColors(containerColor = ringActiveColor),
                            modifier = Modifier
                                .weight(1.4f)
                                .height(48.dp)
                                .testTag("timer_toggle_button"),
                        ) {
                            Icon(
                                imageVector = if (timer.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (timer.isRunning) "Pause" else "Start")
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onSaveToLog,
                        enabled = timer.displayElapsedSec > 0L || timer.isRunning,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("timer_save_log_button"),
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Save Session to Data Logs")
                    }

                    AnimatedVisibility(visible = savedMessage != null) {
                        if (savedMessage != null) {
                            Spacer(Modifier.height(10.dp))
                            EditorialPill(
                                text = savedMessage,
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                icon = Icons.Rounded.BookmarkAdded,
                            )
                        }
                    }
                }
            }
        }

        // Quick countdown presets
        item(key = "presets") {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Quick Countdown Presets",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf(5 to "5m", 10 to "10m", 20 to "20m", 45 to "45m", 240 to "4h").forEach { (mins, lbl) ->
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("timer_preset_${mins}m")
                                    .clickable { onApplyPresetMinutes(mins) },
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = lbl,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Tip: Use 10m for tummy time, 20m for nursing/bottle, 45m for a short catnap, or 4h to space pediatric fever medicine checks.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun ModePill(text: String, selected: Boolean, onClick: () -> Unit, testTag: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .height(40.dp)
            .testTag(testTag)
            .clickable(onClick = onClick),
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private fun formatTimerClock(totalSec: Long): String {
    val hrs = totalSec / 3600L
    val mins = (totalSec % 3600L) / 60L
    val secs = totalSec % 60L
    return if (hrs > 0L) {
        String.format("%d:%02d:%02d", hrs, mins, secs)
    } else {
        String.format("%02d:%02d", mins, secs)
    }
}
