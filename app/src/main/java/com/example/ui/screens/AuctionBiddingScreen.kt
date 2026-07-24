package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.TradieLotEntity
import com.example.ui.components.StatusBadge
import com.example.ui.theme.TradieGreenPrimary

@Composable
fun AuctionBiddingScreen(
    lots: List<TradieLotEntity>,
    activeRole: String,
    onPlaceBid: (lotId: String, currentBid: Double, increment: Double) -> Unit
) {
    // Dynamic Bidding Blindness Toggle state: Producer view defaults to TRUE (anonymized)
    var isProducerBlindView by remember { mutableStateOf(activeRole == "Producer") }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Gavel, contentDescription = "Auction", tint = Color(0xFF2563EB))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Dynamic Live Auction Room",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Text(
                    text = "Live competitive bidding with strict buyer identity masking.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Dynamic Bidding Blindness Mode Toggle Banner
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isProducerBlindView) Color(0xFFFEF3C7) else Color(0xFFDBEAFE)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (isProducerBlindView) Icons.Default.Lock else Icons.Default.Security,
                        contentDescription = "Blindness",
                        tint = if (isProducerBlindView) Color(0xFFB45309) else Color(0xFF1E3A8A)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = if (isProducerBlindView) "Producer Blindness Mode: ACTIVE" else "Agent/Buyer Full Transparency Mode",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = if (isProducerBlindView) Color(0xFF92400E) else Color(0xFF1E3A8A)
                        )
                        Text(
                            text = if (isProducerBlindView) "Buyer identities hidden as anonymized A+/A/B+ rankings" else "Real buyer legal identities visible to Agent",
                            fontSize = 11.sp,
                            color = if (isProducerBlindView) Color(0xFFB45309) else Color(0xFF1D4ED8)
                        )
                    }
                }

                Switch(
                    checked = isProducerBlindView,
                    onCheckedChange = { isProducerBlindView = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = Color(0xFFD97706))
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Auction Lots
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(lots) { lot ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(text = lot.commodity, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                                Text(text = "Lot ID: ${lot.id} | Quantity: ${lot.quantityBags} Bags (${lot.weightKg.toInt()} kg)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            StatusBadge(status = lot.status)
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Price & Bidder Rank Card
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF1F5F9), RoundedCornerShape(10.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Floor Price:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("₹${lot.floorPricePerQuintal.toInt()} / Q", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }

                            Column {
                                Text("Current Highest Bid:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(
                                    "₹${lot.currentHighestBid.toInt()} / Q",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 17.sp,
                                    color = Color(0xFF16A34A)
                                )
                            }

                            Column {
                                Text("Highest Bidder:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(
                                    text = if (isProducerBlindView) lot.winningBidderRank else "ITC Spices Ltd (${lot.winningBidderRank})",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF2563EB)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Quick Bidding Buttons
                        Text(text = "Place Incremental Bid:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onPlaceBid(lot.id, lot.currentHighestBid, 100.0) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB))
                            ) {
                                Text("+ ₹100", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = { onPlaceBid(lot.id, lot.currentHighestBid, 250.0) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB))
                            ) {
                                Text("+ ₹250", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }

                            Button(
                                onClick = { onPlaceBid(lot.id, lot.currentHighestBid, 500.0) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = TradieGreenPrimary)
                            ) {
                                Text("+ ₹500", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
