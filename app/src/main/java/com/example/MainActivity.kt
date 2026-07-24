package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.GrokAiSheet
import com.example.ui.components.OfflineSyncBanner
import com.example.ui.components.QualityScannerModal
import com.example.ui.components.RoleLanguageDialog
import com.example.ui.components.TwoTierOtpModal
import com.example.ui.components.UniversalTopBar
import com.example.ui.screens.AdminAccessMatrixScreen
import com.example.ui.screens.AuctionBiddingScreen
import com.example.ui.screens.CommissionAgentConsoleScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DisputesNotificationCenterScreen
import com.example.ui.screens.LotTokenizationScreen
import com.example.ui.screens.WeighmentDisputeScreen
import com.example.ui.theme.TradieGreenPrimary
import com.example.ui.theme.TradieTheme
import com.example.viewmodel.OtpVerificationPayload
import com.example.viewmodel.TradieScreen
import com.example.viewmodel.TradieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TradieTheme {
                TradieApp()
            }
        }
    }
}

@Composable
fun TradieApp(viewModel: TradieViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val activeRole by viewModel.activeRole.collectAsStateWithLifecycle()
    val activeLanguage by viewModel.activeLanguage.collectAsStateWithLifecycle()
    val isOfflineMode by viewModel.isOfflineMode.collectAsStateWithLifecycle()
    val pendingSyncCount by viewModel.pendingSyncCount.collectAsStateWithLifecycle()

    val lots by viewModel.lots.collectAsStateWithLifecycle()
    val bills by viewModel.bills.collectAsStateWithLifecycle()
    val marketPrices by viewModel.marketPrices.collectAsStateWithLifecycle()
    val permissions by viewModel.permissions.collectAsStateWithLifecycle()

    val showRoleLanguageSelector by viewModel.showRoleLanguageSelector.collectAsStateWithLifecycle()
    val showGrokAiCopilot by viewModel.showGrokAiCopilot.collectAsStateWithLifecycle()
    val showQualityScannerModal by viewModel.showQualityScannerModal.collectAsStateWithLifecycle()
    val otpPayload by viewModel.otpPayload.collectAsStateWithLifecycle()
    val toastMessage by viewModel.toastMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(toastMessage) {
        toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearToast()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Column {
                UniversalTopBar(
                    activeRole = activeRole,
                    activeLanguage = activeLanguage,
                    onOpenRoleLanguageSelector = { viewModel.setShowRoleLanguageSelector(true) },
                    onOpenNotifications = { viewModel.navigateTo(TradieScreen.DISPUTES_NOTIFICATIONS) },
                    onOpenSearch = { viewModel.showToast("Global Search: TRADIE Lot Token ID, Farmer, or Mandi") },
                    onOpenQrScanner = { viewModel.setShowQualityScannerModal(true) },
                    onOpenGrokAi = { viewModel.setShowGrokAiCopilot(true) }
                )
                OfflineSyncBanner(
                    isOffline = isOfflineMode,
                    pendingSyncCount = pendingSyncCount,
                    onToggleOffline = { viewModel.toggleOfflineMode() },
                    onManualSync = { viewModel.triggerManualSync() }
                )
            }
        },
        bottomBar = {
            Surface(
                color = Color(0xFFF0F1E8),
                tonalElevation = 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color(0xFFC5C8BA))
            ) {
                NavigationBar(
                    containerColor = Color(0xFFF0F1E8),
                    contentColor = Color(0xFF1A1C18),
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.DASHBOARD,
                        onClick = { viewModel.navigateTo(TradieScreen.DASHBOARD) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                        label = { Text("Home", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.LOT_TOKENIZATION,
                        onClick = { viewModel.navigateTo(TradieScreen.LOT_TOKENIZATION) },
                        icon = { Icon(Icons.Default.QrCode2, contentDescription = "Tokenize") },
                        label = { Text("Tokenize", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.COMMISSION_CONSOLE,
                        onClick = { viewModel.navigateTo(TradieScreen.COMMISSION_CONSOLE) },
                        icon = { Icon(Icons.Default.BusinessCenter, contentDescription = "Back Office") },
                        label = { Text("Back Office", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.AUCTION_BIDDING,
                        onClick = { viewModel.navigateTo(TradieScreen.AUCTION_BIDDING) },
                        icon = { Icon(Icons.Default.Gavel, contentDescription = "Auctions") },
                        label = { Text("Auction", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.WEIGHMENT_DISPUTE,
                        onClick = { viewModel.navigateTo(TradieScreen.WEIGHMENT_DISPUTE) },
                        icon = { Icon(Icons.Default.Balance, contentDescription = "Weighment") },
                        label = { Text("Weighment", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )

                    NavigationBarItem(
                        selected = currentScreen == TradieScreen.ADMIN_ACCESS_MATRIX,
                        onClick = { viewModel.navigateTo(TradieScreen.ADMIN_ACCESS_MATRIX) },
                        icon = { Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin") },
                        label = { Text("Admin", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF1A1C18),
                            selectedTextColor = Color(0xFF1A1C18),
                            indicatorColor = Color(0xFFDDE5D5),
                            unselectedIconColor = Color(0xFF74796D),
                            unselectedTextColor = Color(0xFF74796D)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                TradieScreen.DASHBOARD -> DashboardScreen(
                    activeRole = activeRole,
                    marketPrices = marketPrices,
                    onNavigateTo = { viewModel.navigateTo(it) },
                    onOpenGrokAi = { viewModel.setShowGrokAiCopilot(true) }
                )

                TradieScreen.LOT_TOKENIZATION -> LotTokenizationScreen(
                    lots = lots,
                    onTokenizeLot = { comm, bags, wt, gr, moist, flr, nts ->
                        viewModel.tokenizeNewLot(comm, bags, wt, gr, moist, flr, nts)
                    },
                    onAdvanceState = { id, st -> viewModel.advanceLotState(id, st) }
                )

                TradieScreen.COMMISSION_CONSOLE -> CommissionAgentConsoleScreen(
                    bills = bills,
                    onApproveBill = { viewModel.approveBill(it) },
                    onDiscountBillWithOtp = { billId, prodName, amt ->
                        viewModel.triggerTwoTierOtp(
                            OtpVerificationPayload(
                                title = "Bill Discounting Authorization for $billId",
                                description = "Mutual OTP signature required between Commission Agent and NBFC Partner for ₹${amt.toInt()} disbursement to $prodName.",
                                party1Role = "Commission Agent",
                                party2Role = "NBFC / Bank Officer",
                                onConfirmAction = {
                                    viewModel.discountBill(billId)
                                    viewModel.clearOtpPayload()
                                }
                            )
                        )
                    }
                )

                TradieScreen.WEIGHMENT_DISPUTE -> WeighmentDisputeScreen(
                    onConfirmFinalWeighment = { totalKg ->
                        viewModel.showToast("Weighment of $totalKg kg confirmed and signed on ledger.")
                    }
                )

                TradieScreen.AUCTION_BIDDING -> AuctionBiddingScreen(
                    lots = lots,
                    activeRole = activeRole,
                    onPlaceBid = { lotId, curBid, inc ->
                        viewModel.placeAnonymizedBid(lotId, curBid, inc)
                    }
                )

                TradieScreen.ADMIN_ACCESS_MATRIX -> AdminAccessMatrixScreen(
                    permissions = permissions,
                    onUpdatePermission = { viewModel.updatePermission(it) },
                    onRectifyEntityWithJustification = { entId, just ->
                        viewModel.showToast("Record $entId rectified in PostgreSQL master. Audit reason: $just")
                    }
                )

                TradieScreen.DISPUTES_NOTIFICATIONS -> DisputesNotificationCenterScreen()
            }
        }

        // Active Modals & Dialogs Wiring
        if (showRoleLanguageSelector) {
            RoleLanguageDialog(
                selectedRole = activeRole,
                selectedLanguage = activeLanguage,
                onRoleSelected = { viewModel.setRole(it) },
                onLanguageSelected = { viewModel.setLanguage(it) },
                onDismiss = { viewModel.setShowRoleLanguageSelector(false) }
            )
        }

        if (showGrokAiCopilot) {
            GrokAiSheet(
                activeRole = activeRole,
                onDismiss = { viewModel.setShowGrokAiCopilot(false) }
            )
        }

        if (showQualityScannerModal) {
            QualityScannerModal(
                onDismiss = { viewModel.setShowQualityScannerModal(false) },
                onVerifyLotToken = { lotId ->
                    viewModel.navigateTo(TradieScreen.LOT_TOKENIZATION)
                    viewModel.showToast("Loaded Lot Digital Twin: $lotId")
                }
            )
        }

        otpPayload?.let { payload ->
            TwoTierOtpModal(
                payload = payload,
                onDismiss = { viewModel.clearOtpPayload() }
            )
        }
    }
}
