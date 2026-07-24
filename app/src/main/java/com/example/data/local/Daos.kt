package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LotDao {
    @Query("SELECT * FROM tradie_lots ORDER BY timestamp DESC")
    fun getAllLots(): Flow<List<TradieLotEntity>>

    @Query("SELECT * FROM tradie_lots WHERE id = :id")
    suspend fun getLotById(id: String): TradieLotEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLot(lot: TradieLotEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLots(lots: List<TradieLotEntity>)

    @Update
    suspend fun updateLot(lot: TradieLotEntity)

    @Query("UPDATE tradie_lots SET status = :newStatus WHERE id = :lotId")
    suspend fun updateLotStatus(lotId: String, newStatus: String)

    @Query("UPDATE tradie_lots SET currentHighestBid = :bidAmount, winningBidderRank = :bidderRank WHERE id = :lotId")
    suspend fun updateBid(lotId: String, bidAmount: Double, bidderRank: String)
}

@Dao
interface BillDao {
    @Query("SELECT * FROM pending_bills")
    fun getAllBills(): Flow<List<PendingBillEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBill(bill: PendingBillEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBills(bills: List<PendingBillEntity>)

    @Query("UPDATE pending_bills SET status = :status WHERE billId = :billId")
    suspend fun updateBillStatus(billId: String, status: String)
}

@Dao
interface ActivityDao {
    @Query("SELECT * FROM farm_activities ORDER BY activityId DESC")
    fun getAllActivities(): Flow<List<FarmActivityEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: FarmActivityEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivities(activities: List<FarmActivityEntity>)
}

@Dao
interface PriceDao {
    @Query("SELECT * FROM market_prices")
    fun getAllMarketPrices(): Flow<List<MarketPriceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMarketPrices(prices: List<MarketPriceEntity>)
}

@Dao
interface AccessMatrixDao {
    @Query("SELECT * FROM access_matrix")
    fun getAllPermissions(): Flow<List<AccessMatrixEntity>>

    @Query("SELECT * FROM access_matrix WHERE role = :role")
    fun getPermissionsForRole(role: String): Flow<List<AccessMatrixEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPermissions(permissions: List<AccessMatrixEntity>)

    @Update
    suspend fun updatePermission(permission: AccessMatrixEntity)
}
