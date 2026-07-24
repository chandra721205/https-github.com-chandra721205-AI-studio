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
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhonelinkRing
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import com.example.ui.components.StatusBadge
import com.example.ui.theme.TradieGreenPrimary

data class AppNotification(
    val title: String,
    val description: String,
    val time: String,
    val channel: String, // PUSH, SMS, WHATSAPP, IN_APP
    val isUrgent: Boolean
)

data class QualityDisputeItem(
    val disputeId: String,
    val lotId: String,
    val buyerRank: String,
    val producerName: String,
    val claimedIssue: String,
    val proposedPriceReduction: Double,
    val status: String
)

@Composable
fun DisputesNotificationCenterScreen() {
    var activeTab by remember { mutableStateOf(0) } // 0: Unified Notifications, 1: Quality & Cancellation Disputes

    val notifications = remember {
        listOf(
            AppNotification("High Bid Placed!", "Bidder A+ raised bid to ₹19,600/Q on Chilli Lot LOT-2026-CHIL-9842.", "5 mins ago", "PUSH", true),
            AppNotification("Weighment Paired", "Device B BT Scale #9041 paired with Terminal A in Guntur Yard.", "20 mins ago", "IN_APP", false),
            AppNotification("WhatsApp Permit Sent", "QR Transport Permit #TP-9812 generated & sent to Transporter via WhatsApp.", "1 hour ago", "WHATSAPP", false),
            AppNotification("Bill Discounting Disbursed", "SBI Agri released ₹798,200 for Bill BILL-8821.", "2 hours ago", "SMS", true)
        )
    }

    val disputes = remember {
        listOf(
            QualityDisputeItem(
                disputeId = "DSP-2026-041",
                lotId = "LOT-2026-TURM-3304",
                buyerRank = "Bidder A+",
                producerName = "Suresh Reddy",
                claimedIssue = "Moisture discrepancy: Declared 10% vs Verified 11.8%",
                proposedPriceReduction = 400.0,
                status = "PENDING_REVIEW"
            )
        )
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Unified Notification & Disputes Center",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Cross-channel alert engine (Push/Email/SMS/WhatsApp) & Quality Arbitration.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        TabRow(selectedTabIndex = activeTab) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Notifications", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Quality Disputes", fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        when (activeTab) {
            0 -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(notifications) { n ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (n.isUrgent) Color(0xFFFEF3C7) else MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            when (n.channel) {
                                                "WHATSAPP" -> Color(0xFF25D366)
                                                "SMS" -> Color(0xFF2563EB)
                                                "PUSH" -> Color(0xFFD97706)
                                                else -> TradieGreenPrimary
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                        .padding(8.dp)
                                ) {
                                    Icon(
                                        imageVector = when (n.channel) {
                                            "WHATSAPP" -> Icons.Default.Chat
                                            "SMS" -> Icons.Default.Sms
                                            "PUSH" -> Icons.Default.PhonelinkRing
                                            else -> Icons.Default.Notifications
                                        },
                                        contentDescription = n.channel,
                                        tint = Color.White
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(text = n.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text(text = n.time, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(text = n.description, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(disputes) { d ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = d.disputeId, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFFDC2626))
                                    StatusBadge(status = d.status)
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = "Lot Ref: ${d.lotId} | Producer: ${d.producerName}", fontSize = 12.sp)
                                Text(text = "Disputing Buyer: ${d.buyerRank}", fontSize = 12.sp, fontWeight = FontWeight.Bold)

                                Spacer(modifier = Modifier.height(8.dp))

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFFFEE2E2), RoundedCornerShape(10.dp))
                                        .padding(10.dp)
                                ) {
                                    Text(text = "Claimed Discrepancy:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFF991B1B))
                                    Text(text = d.claimedIssue, fontSize = 12.sp, color = Color(0xFF7F1D1D))
                                    Text(text = "Buyer Proposed Reduction: - ₹${d.proposedPriceReduction.toInt()} / Q", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF991B1B))
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                                    ) {
                                        Text("Reject & Cancel Sale", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }

                                    Button(
                                        onClick = { },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = TradieGreenPrimary)
                                    ) {
                                        Text("Accept Compromise", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
