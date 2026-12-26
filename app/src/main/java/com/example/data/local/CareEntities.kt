package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "care_logs")
data class CareLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String, // "FEED", "SLEEP", "DIAPER", "HEALTH", "GROWTH"
    val timestampMillis: Long = System.currentTimeMillis(),
    val primaryValue: String, // e.g., "6 oz", "75 min", "Wet + Dirty", "98.6°F", "18.4 lb"
    val secondaryValue: String = "", // e.g., "Bottle", "Nap 1", "Left -> Right", "27.5 in"
    val durationMinutes: Int = 0,
    val amountOz: Float = 0f,
    val notes: String = "",
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // "Feed", "Sleep", "Medicine", "Vitamin", "Play", "Bath"
    val hour: Int,
    val minute: Int,
    val repeatsDaily: Boolean = true,
    val isEnabled: Boolean = false,
)

@Entity(tableName = "product_items")
data class ProductItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String, // "Feeding", "Sleep", "Safety", "Health & Remedies", "Play & Grooming", "Travel"
    val priority: String, // "Essential" or "Helpful"
    val reason: String,
    val isOwned: Boolean = false,
    val isCustom: Boolean = false,
)
