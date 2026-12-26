package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        CareLogEntity::class,
        ReminderEntity::class,
        ProductItemEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class LittleSproutDatabase : RoomDatabase() {
    abstract fun careLogDao(): CareLogDao
    abstract fun reminderDao(): ReminderDao
    abstract fun productItemDao(): ProductItemDao

    companion object {
        @Volatile
        private var INSTANCE: LittleSproutDatabase? = null

        fun getInstance(context: Context): LittleSproutDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    LittleSproutDatabase::class.java,
                    "little_sprout_local.db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}
