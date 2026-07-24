package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AccessMatrixEntity
import com.example.data.local.FarmActivityEntity
import com.example.data.local.MarketPriceEntity
import com.example.data.local.PendingBillEntity
import com.example.data.local.TradieDatabase
import com.example.data.local.TradieLotEntity
import com.example.repository.TradieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class TradieScreen {
    DASHBOARD,
    LOT_TOKENIZATION,
    COMMISSION_CONSOLE,
    WEIGHMENT_DISPUTE,
    AUCTION_BIDDING,
    ADMIN_ACCESS_MATRIX,
    DISPUTES_NOTIFICATIONS
}

data class OtpVerificationPayload(
    val title: String,
    val description: String,
    val party1Role: String,
    val party2Role: String,
    val onConfirmAction: () -> Unit
)

class TradieViewModel(application: Application) : AndroidViewModel(application) {
    private val db = TradieDatabase.getDatabase(application)
    private val repository = TradieRepository(
        db.lotDao(),
        db.billDao(),
        db.activityDao(),
        db.priceDao(),
        db.accessMatrixDao()
    )

    val lots: StateFlow<List<TradieLotEntity>> = repository.allLots.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val bills: StateFlow<List<PendingBillEntity>> = repository.allBills.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val activities: StateFlow<List<FarmActivityEntity>> = repository.allActivities.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val marketPrices: StateFlow<List<MarketPriceEntity>> = repository.allMarketPrices.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val permissions: StateFlow<List<AccessMatrixEntity>> = repository.allPermissions.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Shell Navigation & Role/Language State
    private val _currentScreen = MutableStateFlow(TradieScreen.DASHBOARD)
    val currentScreen: StateFlow<TradieScreen> = _currentScreen.asStateFlow()

    private val _activeRole = MutableStateFlow("Producer")
    val activeRole: StateFlow<String> = _activeRole.asStateFlow()

    private val _activeLanguage = MutableStateFlow("English")
    val activeLanguage: StateFlow<String> = _activeLanguage.asStateFlow()

    private val _isOfflineMode = MutableStateFlow(false)
    val isOfflineMode: StateFlow<Boolean> = _isOfflineMode.asStateFlow()

    private val _pendingSyncCount = MutableStateFlow(2)
    val pendingSyncCount: StateFlow<Int> = _pendingSyncCount.asStateFlow()

    // Modals & Panels State
    private val _showRoleLanguageSelector = MutableStateFlow(true) // Shown on launch
    val showRoleLanguageSelector: StateFlow<Boolean> = _showRoleLanguageSelector.asStateFlow()

    private val _showGrokAiCopilot = MutableStateFlow(false)
    val showGrokAiCopilot: StateFlow<Boolean> = _showGrokAiCopilot.asStateFlow()

    private val _showQualityScannerModal = MutableStateFlow(false)
    val showQualityScannerModal: StateFlow<Boolean> = _showQualityScannerModal.asStateFlow()

    private val _showGlobalSearchModal = MutableStateFlow(false)
    val showGlobalSearchModal: StateFlow<Boolean> = _showGlobalSearchModal.asStateFlow()

    private val _otpPayload = MutableStateFlow<OtpVerificationPayload?>(null)
    val otpPayload: StateFlow<OtpVerificationPayload?> = _otpPayload.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
        }
    }

    fun navigateTo(screen: TradieScreen) {
        _currentScreen.value = screen
    }

    fun setRole(role: String) {
        _activeRole.value = role
    }

    fun setLanguage(language: String) {
        _activeLanguage.value = language
    }

    fun toggleOfflineMode() {
        _isOfflineMode.value = !_isOfflineMode.value
        if (!_isOfflineMode.value) {
            // Simulated auto-sync
            _pendingSyncCount.value = 0
            showToast("Offline queue synchronized with PostgreSQL master node!")
        } else {
            _pendingSyncCount.value = 2
            showToast("Offline mode active. Records saved locally on device.")
        }
    }

    fun triggerManualSync() {
        viewModelScope.launch {
            _pendingSyncCount.value = 0
            _isOfflineMode.value = false
            showToast("Sync complete: 2 offline lot entries & weighment logs updated.")
        }
    }

    fun setShowRoleLanguageSelector(show: Boolean) {
        _showRoleLanguageSelector.value = show
    }

    fun setShowGrokAiCopilot(show: Boolean) {
        _showGrokAiCopilot.value = show
    }

    fun setShowQualityScannerModal(show: Boolean) {
        _showQualityScannerModal.value = show
    }

    fun setShowGlobalSearchModal(show: Boolean) {
        _showGlobalSearchModal.value = show
    }

    fun triggerTwoTierOtp(payload: OtpVerificationPayload) {
        _otpPayload.value = payload
    }

    fun clearOtpPayload() {
        _otpPayload.value = null
    }

    fun showToast(msg: String) {
        _toastMessage.value = msg
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    // Business Logic Actions
    fun tokenizeNewLot(commodity: String, quantityBags: Int, weightKg: Double, grade: String, moisturePct: Double, floorPrice: Double, farmNotes: String) {
        viewModelScope.launch {
            val nextLotNumber = (1000..9999).random()
            val newLot = TradieLotEntity(
                id = "LOT-2026-NEW-$nextLotNumber",
                commodity = commodity,
                producerName = "Current Producer",
                quantityBags = quantityBags,
                weightKg = weightKg,
                grade = grade,
                moisturePct = moisturePct,
                status = "PENDING_REVIEW",
                farmPracticeHistory = farmNotes,
                floorPricePerQuintal = floorPrice,
                currentHighestBid = floorPrice,
                winningBidderRank = "Pending Bids",
                qrToken = "TRADIE-QR-NEW-$nextLotNumber"
            )
            repository.createLot(newLot)
            if (_isOfflineMode.value) {
                _pendingSyncCount.value += 1
            }
            showToast("Digital Twin Tokenized: LOT-2026-NEW-$nextLotNumber")
        }
    }

    fun advanceLotState(lotId: String, currentStatus: String) {
        val nextStatus = when (currentStatus) {
            "Draft" -> "PENDING_REVIEW"
            "PENDING_REVIEW" -> "VERIFIED"
            "VERIFIED" -> "READY_FOR_AUCTION"
            "READY_FOR_AUCTION" -> "AUCTION_RUNNING"
            "AUCTION_RUNNING" -> "WINNER_CONFIRMED"
            "WINNER_CONFIRMED" -> "AWAITING_SAMPLING"
            "AWAITING_SAMPLING" -> "QUALITY_APPROVED"
            "QUALITY_APPROVED" -> "AWAITING_WEIGHMENT"
            "AWAITING_WEIGHMENT" -> "WEIGHED"
            "WEIGHED" -> "SETTLED"
            else -> "SETTLED"
        }
        viewModelScope.launch {
            repository.updateLotStatus(lotId, nextStatus)
            showToast("Lot state transitioned to $nextStatus")
        }
    }

    fun placeAnonymizedBid(lotId: String, currentBid: Double, increment: Double) {
        viewModelScope.launch {
            val newBid = currentBid + increment
            val ranks = listOf("Bidder A+", "Bidder A", "Bidder B+", "Bidder B")
            val nextRank = ranks.random()
            repository.placeBid(lotId, newBid, nextRank)
            showToast("New High Bid: ₹${newBid.toInt()} by $nextRank")
        }
    }

    fun approveBill(billId: String) {
        viewModelScope.launch {
            repository.approveBill(billId)
            showToast("Bill $billId Approved & Transferred to Settlement Queue.")
        }
    }

    fun discountBill(billId: String) {
        viewModelScope.launch {
            repository.discountBill(billId)
            showToast("Bill Discounting Executed for $billId via Partner NBFC!")
        }
    }

    fun addFarmActivityLog(plot: String, type: String, notes: String) {
        viewModelScope.launch {
            val actId = "ACT-${(200..999).random()}"
            val newAct = FarmActivityEntity(
                activityId = actId,
                plotName = plot,
                activityType = type,
                date = "Today",
                notes = notes,
                verified = true,
                coinsEarned = 50
            )
            repository.addFarmActivity(newAct)
            showToast("Activity logged! Earned 50 Tradie Reward Coins.")
        }
    }

    fun updatePermission(permission: AccessMatrixEntity) {
        viewModelScope.launch {
            repository.updatePermission(permission)
            showToast("Permission updated for ${permission.role} in ${permission.module}")
        }
    }
}
