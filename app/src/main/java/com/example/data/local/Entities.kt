package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tradie_lots")
data class TradieLotEntity(
    @PrimaryKey val id: String, // e.g., "LOT-2026-CHIL-9842"
    val commodity: String, // e.g., "Chilli (Teja)"
    val producerName: String,
    val quantityBags: Int,
    val weightKg: Double,
    val grade: String, // e.g., "A+", "A", "B+"
    val moisturePct: Double,
    val status: String, // DRAFT, PENDING_REVIEW, VERIFIED, READY_FOR_AUCTION, AUCTION_RUNNING, WINNER_CONFIRMED, AWAITING_SAMPLING, QUALITY_APPROVED, AWAITING_WEIGHMENT, WEIGHED, SETTLED
    val farmPracticeHistory: String, // JSON / Summary of farm inputs
    val floorPricePerQuintal: Double,
    val currentHighestBid: Double,
    val winningBidderRank: String, // "Bidder A+", "Bidder A", etc. (Dynamic Bidding Blindness)
    val qrToken: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "pending_bills")
data class PendingBillEntity(
    @PrimaryKey val billId: String, // e.g., "BILL-8821"
    val lotId: String,
    val producerName: String,
    val buyerRank: String,
    val grossAmount: Double,
    val advancesDeducted: Double,
    val netPayable: Double,
    val status: String, // PENDING_APPROVAL, APPROVED, DISCOUNTED, PAID
    val dueDate: String
)

@Entity(tableName = "farm_activities")
data class FarmActivityEntity(
    @PrimaryKey val activityId: String,
    val plotName: String,
    val activityType: String, // Sowing, Irrigation, Fertigation, Pest Control, Harvest
    val date: String,
    val notes: String,
    val verified: Boolean,
    val coinsEarned: Int
)

@Entity(tableName = "market_prices")
data class MarketPriceEntity(
    @PrimaryKey val id: String,
    val commodity: String,
    val mandiName: String,
    val minPrice: Double,
    val maxPrice: Double,
    val modalPrice: Double,
    val changeTrend: String, // e.g., "+2.4%"
    val updatedAt: String
)

@Entity(tableName = "access_matrix")
data class AccessMatrixEntity(
    @PrimaryKey val id: String, // role_module_action
    val role: String, // Producer, Commission Agent, Buyer, Storage, Admin
    val module: String, // Identity, Production, Trading, Logistics, Finance, Intelligence, Platform
    val canCreate: Boolean,
    val canView: Boolean,
    val canEdit: Boolean,
    val canDelete: Boolean,
    val canApprove: Boolean
)
