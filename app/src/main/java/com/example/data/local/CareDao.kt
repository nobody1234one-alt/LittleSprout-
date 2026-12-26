package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CareLogDao {
    @Query("SELECT * FROM care_logs ORDER BY timestampMillis DESC")
    fun observeAllLogs(): Flow<List<CareLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: CareLogEntity): Long

    @Query("DELETE FROM care_logs WHERE id = :id")
    suspend fun deleteLog(id: Long)
}

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders ORDER BY hour ASC, minute ASC")
    fun observeAllReminders(): Flow<List<ReminderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity): Long

    @Update
    suspend fun updateReminder(reminder: ReminderEntity)

    @Query("DELETE FROM reminders WHERE id = :id")
    suspend fun deleteReminder(id: Long)

    @Query("SELECT COUNT(*) FROM reminders")
    suspend fun countReminders(): Int
}

@Dao
interface ProductItemDao {
    @Query("SELECT * FROM product_items ORDER BY isOwned ASC, category ASC, name ASC")
    fun observeAllProducts(): Flow<List<ProductItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertProductsIgnore(items: List<ProductItemEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(item: ProductItemEntity)

    @Query("UPDATE product_items SET isOwned = :owned WHERE id = :id")
    suspend fun setOwned(id: String, owned: Boolean)

    @Query("DELETE FROM product_items WHERE id = :id")
    suspend fun deleteProduct(id: String)
}
