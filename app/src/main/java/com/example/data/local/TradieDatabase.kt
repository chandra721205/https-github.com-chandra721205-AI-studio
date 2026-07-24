package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TradieLotEntity::class,
        PendingBillEntity::class,
        FarmActivityEntity::class,
        MarketPriceEntity::class,
        AccessMatrixEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TradieDatabase : RoomDatabase() {
    abstract fun lotDao(): LotDao
    abstract fun billDao(): BillDao
    abstract fun activityDao(): ActivityDao
    abstract fun priceDao(): PriceDao
    abstract fun accessMatrixDao(): AccessMatrixDao

    companion object {
        @Volatile
        private var INSTANCE: TradieDatabase? = null

        fun getDatabase(context: Context): TradieDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TradieDatabase::class.java,
                    "tradie_agri_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
