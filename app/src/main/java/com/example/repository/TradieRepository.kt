package com.example.repository

import com.example.data.local.AccessMatrixDao
import com.example.data.local.AccessMatrixEntity
import com.example.data.local.ActivityDao
import com.example.data.local.BillDao
import com.example.data.local.FarmActivityEntity
import com.example.data.local.LotDao
import com.example.data.local.MarketPriceEntity
import com.example.data.local.PendingBillEntity
import com.example.data.local.PriceDao
import com.example.data.local.TradieLotEntity
import kotlinx.coroutines.flow.Flow

class TradieRepository(
    private val lotDao: LotDao,
    private val billDao: BillDao,
    private val activityDao: ActivityDao,
    private val priceDao: PriceDao,
    private val accessMatrixDao: AccessMatrixDao
) {
    val allLots: Flow<List<TradieLotEntity>> = lotDao.getAllLots()
    val allBills: Flow<List<PendingBillEntity>> = billDao.getAllBills()
    val allActivities: Flow<List<FarmActivityEntity>> = activityDao.getAllActivities()
    val allMarketPrices: Flow<List<MarketPriceEntity>> = priceDao.getAllMarketPrices()
    val allPermissions: Flow<List<AccessMatrixEntity>> = accessMatrixDao.getAllPermissions()

    suspend fun createLot(lot: TradieLotEntity) {
        lotDao.insertLot(lot)
    }

    suspend fun updateLotStatus(lotId: String, newStatus: String) {
        lotDao.updateLotStatus(lotId, newStatus)
    }

    suspend fun placeBid(lotId: String, bidAmount: Double, bidderRank: String) {
        lotDao.updateBid(lotId, bidAmount, bidderRank)
    }

    suspend fun approveBill(billId: String) {
        billDao.updateBillStatus(billId, "APPROVED")
    }

    suspend fun discountBill(billId: String) {
        billDao.updateBillStatus(billId, "DISCOUNTED")
    }

    suspend fun addFarmActivity(activity: FarmActivityEntity) {
        activityDao.insertActivity(activity)
    }

    suspend fun updatePermission(permission: AccessMatrixEntity) {
        accessMatrixDao.updatePermission(permission)
    }

    suspend fun seedInitialDataIfEmpty() {
        // Seed Market Prices
        val initialPrices = listOf(
            MarketPriceEntity("1", "Chilli (Teja)", "Guntur Yard, AP", 18200.0, 21500.0, 19800.0, "+2.4%", "10 mins ago"),
            MarketPriceEntity("2", "Cotton (MCU-5)", "Warangal Yard, TS", 7100.0, 7850.0, 7500.0, "+1.1%", "25 mins ago"),
            MarketPriceEntity("3", "Paddy (BPT 5204)", "Nizamabad Yard, TS", 2200.0, 2450.0, 2350.0, "-0.5%", "1 hour ago"),
            MarketPriceEntity("4", "Turmeric (Finger)", "Nizamabad Yard, TS", 13500.0, 16200.0, 14800.0, "+3.2%", "15 mins ago"),
            MarketPriceEntity("5", "Cumin (Jeera)", "Unjha Yard, GJ", 28000.0, 31200.0, 29500.0, "+0.8%", "30 mins ago")
        )
        priceDao.insertMarketPrices(initialPrices)

        // Seed Lots
        val initialLots = listOf(
            TradieLotEntity(
                id = "LOT-2026-CHIL-9842",
                commodity = "Chilli (Teja Grade 1)",
                producerName = "Ramesh Kumar (Guntur)",
                quantityBags = 100,
                weightKg = 4200.0,
                grade = "A+",
                moisturePct = 9.8,
                status = "AUCTION_RUNNING",
                farmPracticeHistory = "Drip fertigation logged, Zero chemical spray in last 21 days. Soil moisture 18%. Verified photo evidence.",
                floorPricePerQuintal = 18500.0,
                currentHighestBid = 19600.0,
                winningBidderRank = "Bidder A+",
                qrToken = "TRADIE-QR-LOT-9842"
            ),
            TradieLotEntity(
                id = "LOT-2026-COTT-7731",
                commodity = "Cotton (MCU-5 Long Staple)",
                producerName = "Lakshmi Narayana (Warangal)",
                quantityBags = 85,
                weightKg = 3400.0,
                grade = "A",
                moisturePct = 8.2,
                status = "READY_FOR_AUCTION",
                farmPracticeHistory = "Organic fertilizer applied, IPM pest management verified.",
                floorPricePerQuintal = 7200.0,
                currentHighestBid = 7450.0,
                winningBidderRank = "Bidder B+",
                qrToken = "TRADIE-QR-LOT-7731"
            ),
            TradieLotEntity(
                id = "LOT-2026-PADD-5512",
                commodity = "Paddy (BPT Sona Masoori)",
                producerName = "Venkata Rao (Krishna)",
                quantityBags = 200,
                weightKg = 10000.0,
                grade = "B+",
                moisturePct = 12.1,
                status = "AWAITING_WEIGHMENT",
                farmPracticeHistory = "SRI cultivation method, certified seed lot #4421.",
                floorPricePerQuintal = 2250.0,
                currentHighestBid = 2380.0,
                winningBidderRank = "Bidder A",
                qrToken = "TRADIE-QR-LOT-5512"
            ),
            TradieLotEntity(
                id = "LOT-2026-TURM-3304",
                commodity = "Turmeric (Salem Finger)",
                producerName = "Suresh Reddy (Nizamabad)",
                quantityBags = 120,
                weightKg = 6000.0,
                grade = "A+",
                moisturePct = 10.0,
                status = "VERIFIED",
                farmPracticeHistory = "Steam cured, curcumin 4.8% lab tested.",
                floorPricePerQuintal = 14000.0,
                currentHighestBid = 14800.0,
                winningBidderRank = "Bidder A+",
                qrToken = "TRADIE-QR-LOT-3304"
            )
        )
        lotDao.insertLots(initialLots)

        // Seed Pending Bills
        val initialBills = listOf(
            PendingBillEntity("BILL-8821", "LOT-2026-CHIL-9842", "Ramesh Kumar", "Bidder A+", 823200.0, 25000.0, 798200.0, "PENDING_APPROVAL", "Due in 15 days"),
            PendingBillEntity("BILL-7740", "LOT-2026-COTT-7731", "Lakshmi Narayana", "Bidder B+", 253300.0, 10000.0, 243300.0, "APPROVED", "Due in 10 days"),
            PendingBillEntity("BILL-5519", "LOT-2026-PADD-5512", "Venkata Rao", "Bidder A", 238000.0, 15000.0, 223000.0, "DISCOUNTED", "Due in 30 days")
        )
        billDao.insertBills(initialBills)

        // Seed Farm Activities
        val initialActivities = listOf(
            FarmActivityEntity("ACT-101", "Plot #1 Chilli", "Sowing & Seed Bed", "12 May 2026", "Teja hybrid seed sown with trichoderma treatment", true, 50),
            FarmActivityEntity("ACT-102", "Plot #1 Chilli", "Drip Fertigation", "02 June 2026", "19-19-19 water soluble fertilizer via drip", true, 30),
            FarmActivityEntity("ACT-103", "Plot #1 Chilli", "IPM Neem Spray", "20 June 2026", "Organic neem oil spray for thrips prevention", true, 40),
            FarmActivityEntity("ACT-104", "Plot #1 Chilli", "Harvest & Sun Drying", "15 July 2026", "Manual picking of red chillies, sun dried on tarpaulin", true, 100)
        )
        activityDao.insertActivities(initialActivities)

        // Seed Access Matrix Permissions
        val roles = listOf("Producer", "Commission Agent", "Buyer/Trader", "Storage Operator", "Admin")
        val modules = listOf("Identity & KYC", "Production", "Trading & Auction", "Logistics & Weighment", "Finance & Ledger", "Command & Control")

        val initialPermissions = mutableListOf<AccessMatrixEntity>()
        for (r in roles) {
            for (m in modules) {
                val canC = r == "Producer" || r == "Commission Agent" || r == "Admin"
                val canV = true
                val canE = r == "Commission Agent" || r == "Admin"
                val canD = r == "Admin"
                val canA = r == "Commission Agent" || r == "Admin" || r == "Storage Operator"
                initialPermissions.add(
                    AccessMatrixEntity(
                        id = "${r}_${m}".replace(" ", "_").replace("/", "_"),
                        role = r,
                        module = m,
                        canCreate = canC,
                        canView = canV,
                        canEdit = canE,
                        canDelete = canD,
                        canApprove = canA
                    )
                )
            }
        }
        accessMatrixDao.insertPermissions(initialPermissions)
    }
}
