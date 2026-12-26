package com.example.data.local

import com.example.data.RecommendationsAndProductsData
import kotlinx.coroutines.flow.Flow

class CareTrackerRepository(private val db: LittleSproutDatabase) {

    val allLogs: Flow<List<CareLogEntity>> = db.careLogDao().observeAllLogs()
    val allReminders: Flow<List<ReminderEntity>> = db.reminderDao().observeAllReminders()
    val allProducts: Flow<List<ProductItemEntity>> = db.productItemDao().observeAllProducts()

    suspend fun ensureSeeded() {
        db.productItemDao().insertProductsIgnore(RecommendationsAndProductsData.starterProducts)
        if (db.reminderDao().countReminders() == 0) {
            val defaults = listOf(
                ReminderEntity(title = "Morning Milk Feed", category = "Feed", hour = 7, minute = 0, repeatsDaily = true, isEnabled = false),
                ReminderEntity(title = "Vitamin D Drops", category = "Vitamin", hour = 8, minute = 30, repeatsDaily = true, isEnabled = false),
                ReminderEntity(title = "Morning Nap Wind-Down", category = "Sleep", hour = 9, minute = 30, repeatsDaily = true, isEnabled = false),
                ReminderEntity(title = "Tummy Time & Floor Play", category = "Play", hour = 11, minute = 0, repeatsDaily = true, isEnabled = false),
                ReminderEntity(title = "Evening Bath & Bedtime", category = "Bath", hour = 18, minute = 45, repeatsDaily = true, isEnabled = false),
            )
            defaults.forEach { db.reminderDao().insertReminder(it) }
        }
    }

    suspend fun addLog(log: CareLogEntity): Long = db.careLogDao().insertLog(log)

    suspend fun deleteLog(id: Long) = db.careLogDao().deleteLog(id)

    suspend fun saveReminder(reminder: ReminderEntity): Long = db.reminderDao().insertReminder(reminder)

    suspend fun updateReminder(reminder: ReminderEntity) = db.reminderDao().updateReminder(reminder)

    suspend fun deleteReminder(id: Long) = db.reminderDao().deleteReminder(id)

    suspend fun toggleProductOwned(id: String, currentOwned: Boolean) {
        db.productItemDao().setOwned(id, !currentOwned)
    }

    suspend fun addCustomProduct(name: String, category: String, priority: String, reason: String) {
        val cleanId = "custom_${System.currentTimeMillis()}"
        db.productItemDao().insertProduct(
            ProductItemEntity(
                id = cleanId,
                name = name.trim(),
                category = category,
                priority = priority,
                reason = reason.trim().ifEmpty { "Added to your shopping list" },
                isOwned = false,
                isCustom = true,
            )
        )
    }

    suspend fun deleteProduct(id: String) = db.productItemDao().deleteProduct(id)
}
