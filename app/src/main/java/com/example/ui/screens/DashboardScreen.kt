package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.MarketPriceEntity
import com.example.ui.components.StatusBadge
import com.example.ui.theme.TradieGreenPrimary
import com.example.viewmodel.TradieScreen

@Composable
fun DashboardScreen(
    activeRole: String,
    marketPrices: List<MarketPriceEntity>,
    onNavigateTo: (TradieScreen) -> Unit,
    onOpenGrokAi: () -> Unit
) {
    val scrollState = rememberScrollState()

    // Profitability Estimator local state
    var acresText by remember { mutableStateOf("5") }
    var expectedYieldQuintal by remember { mutableStateOf("40") }
    var expectedPriceQuintal by remember { mutableStateOf("19500") }

    val acres = acresText.toDoubleOrNull() ?: 0.0
    val yieldQ = expectedYieldQuintal.toDoubleOrNull() ?: 0.0
    val priceQ = expectedPriceQuintal.toDoubleOrNull() ?: 0.0
    val totalRevenue = yieldQ * priceQ
    val estimatedCost = acres * 28000.0 // avg cultivation cost per acre
    val estimatedNetProfit = totalRevenue - estimatedCost

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFBFDF7))
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Welcome Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Dashboard Overview",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C18)
                )
                Text(
                    text = "National Commodity Trading & Settlement Network",
                    fontSize = 12.sp,
                    color = Color(0xFF43493E)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quick Workspace Shortcuts Grid (Clean Minimalism Style Cards)
        Text(
            text = "Quick Workspace Actions",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1C18)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(TradieGreenPrimary)
                    .clickable { onNavigateTo(TradieScreen.LOT_TOKENIZATION) }
                    .padding(16.dp)
            ) {
                Column {
                    Icon(Icons.Default.Add, contentDescription = "Tokenize Lot", tint = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Tokenize Lot", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Digital Twin Creation", color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp)
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFFD97706))
                    .clickable { onNavigateTo(TradieScreen.COMMISSION_CONSOLE) }
                    .padding(16.dp)
            ) {
                Column {
                    Icon(Icons.Default.ReceiptLong, contentDescription = "Deals Console", tint = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Back Office", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Bills & Discounting", color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF2563EB))
                    .clickable { onNavigateTo(TradieScreen.AUCTION_BIDDING) }
                    .padding(16.dp)
            ) {
                Column {
                    Icon(Icons.Default.Gavel, contentDescription = "Auctions", tint = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Live Auction", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Dynamic Bidding", color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp)
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF0D9488))
                    .clickable { onNavigateTo(TradieScreen.WEIGHMENT_DISPUTE) }
                    .padding(16.dp)
            ) {
                Column {
                    Icon(Icons.Default.Balance, contentDescription = "Weighment", tint = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Dual Weighment", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("Pairing & Disputes", color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Live Market Price Ticker Card (Clean Minimalism Sage Card)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(TradieGreenPrimary)
                .padding(18.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Live National Mandi Prices",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Real-Time APMC Feeds Across India",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("LIVE", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(marketPrices) { mp ->
                        Box(
                            modifier = Modifier
                                .width(200.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color.White)
                                .padding(14.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = mp.commodity, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1A1C18))
                                    Text(
                                        text = mp.changeTrend,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (mp.changeTrend.startsWith("+")) Color(0xFF1D3700) else Color(0xFFDC2626)
                                    )
                                }
                                Text(text = mp.mandiName, fontSize = 11.sp, color = Color(0xFF43493E))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "₹${mp.modalPrice.toInt()} / quintal",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = TradieGreenPrimary
                                )
                                Text(
                                    text = "Range: ₹${mp.minPrice.toInt()} - ₹${mp.maxPrice.toInt()}",
                                    fontSize = 10.sp,
                                    color = Color(0xFF74796D)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Active Lot Digital Twin Highlight Card (Clean White Surface with subtle border)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFC5C8BA), RoundedCornerShape(28.dp))
                .padding(18.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Active Commodity Lot", fontSize = 12.sp, color = Color(0xFF43493E), fontWeight = FontWeight.SemiBold)
                        Text("LOT-2026-CHILI-09", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1C18))
                    }
                    StatusBadge(status = "VERIFIED")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Commodity", fontSize = 11.sp, color = Color(0xFF74796D))
                        Text("Guntur Red Chili", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1C18))
                    }
                    Column {
                        Text("Quantity", fontSize = 11.sp, color = Color(0xFF74796D))
                        Text("120 Bags (4.8 MT)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1C18))
                    }
                    Column {
                        Text("Quality Grade", fontSize = 11.sp, color = Color(0xFF74796D))
                        Text("Grade A (98% Moisture)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1D3700))
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Action Button in Clean Minimalism accent style
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFDDE5D5))
                        .clickable { onNavigateTo(TradieScreen.LOT_TOKENIZATION) }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "View Digital Twin Traceability Passport",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1C18)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Weather Risk Alert Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFFEF3C7))
                .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(24.dp))
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD97706)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.Warning, contentDescription = "Weather Alert", tint = Color.White)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Weather Risk Alert: Unseasonal Rain Expected",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = Color(0xFF92400E)
                    )
                    Text(
                        text = "Guntur & Warangal yards: Cover harvested lots with tarpaulins immediately.",
                        fontSize = 11.sp,
                        color = Color(0xFFB45309)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Grok AI Copilot Banner Panel (Light Lavender Clean Minimalism Style)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFF3E8FF))
                .border(1.dp, Color(0xFFD7C2FF), RoundedCornerShape(28.dp))
                .clickable { onOpenGrokAi() }
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2A005E)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Grok AI",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Grok AI Assistant",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2A005E)
                        )
                        Text(
                            text = "Instant market insights & price forecasts",
                            fontSize = 12.sp,
                            color = Color(0xFF5B21B6)
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFF2A005E))
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text("ASK GROK", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Crop Profitability Estimator Tool
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(Color.White)
                .border(1.dp, Color(0xFFC5C8BA), RoundedCornerShape(28.dp))
                .padding(18.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Calculate, contentDescription = "Profit Calculator", tint = Color(0xFFD97706))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Crop Profitability Estimator",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF1A1C18)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = acresText,
                        onValueChange = { acresText = it },
                        label = { Text("Land (Acres)") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = expectedYieldQuintal,
                        onValueChange = { expectedYieldQuintal = it },
                        label = { Text("Yield (Quintals)") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = expectedPriceQuintal,
                    onValueChange = { expectedPriceQuintal = it },
                    label = { Text("Target Price / Quintal (₹)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(14.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFE8F3D7))
                        .padding(14.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Gross Revenue:", fontSize = 13.sp, color = Color(0xFF43493E))
                            Text("₹${totalRevenue.toInt()}", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF1A1C18))
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Est. Input & Labour Cost:", fontSize = 13.sp, color = Color(0xFF43493E))
                            Text("₹${estimatedCost.toInt()}", fontSize = 13.sp, color = Color(0xFFDC2626))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Estimated Net Profit:", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF1D3700))
                            Text("₹${estimatedNetProfit.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = TradieGreenPrimary)
                        }
                    }
                }
            }
        }
    }
}

