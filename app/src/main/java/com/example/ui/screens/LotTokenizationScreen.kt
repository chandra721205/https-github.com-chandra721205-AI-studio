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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Verified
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
import com.example.data.local.TradieLotEntity
import com.example.ui.components.LotCard
import com.example.ui.components.StatusBadge
import com.example.ui.theme.TradieGreenPrimary

@Composable
fun LotTokenizationScreen(
    lots: List<TradieLotEntity>,
    onTokenizeLot: (commodity: String, bags: Int, weight: Double, grade: String, moisture: Double, floorPrice: Double, notes: String) -> Unit,
    onAdvanceState: (lotId: String, currentStatus: String) -> Unit
) {
    var commodityName by remember { mutableStateOf("Chilli (Teja Grade 1)") }
    var bagCountText by remember { mutableStateOf("100") }
    var weightKgText by remember { mutableStateOf("4200") }
    var moisturePctText by remember { mutableStateOf("9.8") }
    var floorPriceText by remember { mutableStateOf("18500") }
    var farmNotes by remember { mutableStateOf("Drip fertigation logged, Zero chemical spray in last 21 days. Soil moisture 18%. Certified photo evidence attached.") }

    var cameraAiAnalysisDone by remember { mutableStateOf(false) }
    var aiGrade by remember { mutableStateOf("A+") }

    val scrollState = rememberScrollState()

    val lifecycleStates = listOf(
        "Draft", "Pending Review", "Verified", "Ready for Auction",
        "Auction Running", "Winner Confirmed", "Awaiting Sampling",
        "Quality Approved", "Awaiting Weighment", "Weighed", "Settled"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Section Header
        Text(
            text = "Lot Tokenization & Traceability (Digital Twin)",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Convert harvested physical lots into tamper-proof Digital Twin Tokens with full provenance history.",
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Create New Digital Twin Form
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Step 1: Harvest & Commodity Specifications",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TradieGreenPrimary
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = commodityName,
                    onValueChange = { commodityName = it },
                    label = { Text("Commodity & Variety") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = bagCountText,
                        onValueChange = { bagCountText = it },
                        label = { Text("Quantity (Bags)") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = weightKgText,
                        onValueChange = { weightKgText = it },
                        label = { Text("Est. Weight (Kg)") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = moisturePctText,
                        onValueChange = { moisturePctText = it },
                        label = { Text("Moisture %") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = floorPriceText,
                        onValueChange = { floorPriceText = it },
                        label = { Text("Floor Price / Quintal (₹)") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Step 2: Farm Practice & Traceability Evidence",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TradieGreenPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = farmNotes,
                    onValueChange = { farmNotes = it },
                    label = { Text("Farm Activity History & Spray Logs") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Camera AI Quality Analysis Simulator
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CameraAlt, contentDescription = "Camera AI", tint = Color(0xFFD97706))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Camera AI Quality Analysis", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Button(
                                onClick = {
                                    cameraAiAnalysisDone = true
                                    aiGrade = listOf("A+", "A", "B+").random()
                                },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706))
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = "Analyze", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Scan Sample")
                            }
                        }

                        if (cameraAiAnalysisDone) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Done", tint = Color(0xFF16A34A))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("AI Predicted Grade: ", fontSize = 13.sp)
                                Text(aiGrade, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = Color(0xFF16A34A))
                                Text(" (Color Uniformity 94%, Zero Mold detected)", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Tokenize CTA
                Button(
                    onClick = {
                        val bags = bagCountText.toIntOrNull() ?: 100
                        val weight = weightKgText.toDoubleOrNull() ?: 4000.0
                        val moisture = moisturePctText.toDoubleOrNull() ?: 10.0
                        val price = floorPriceText.toDoubleOrNull() ?: 18000.0
                        onTokenizeLot(commodityName, bags, weight, aiGrade, moisture, price, farmNotes)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TradieGreenPrimary)
                ) {
                    Icon(Icons.Default.QrCode2, contentDescription = "Tokenize", modifier = Modifier.padding(end = 8.dp))
                    Text("Generate Token & Digital Twin QR", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Existing Tokenized Lots List & Lifecycle State Machine
        Text(
            text = "Active Tokenized Lots (Lifecycle State Machine)",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Every lot moves through strict verified state transitions: Draft → Review → Verified → Auction → Weighment → Settlement.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(10.dp))

        lots.forEach { lot ->
            LotCard(
                lot = lot,
                actionLabel = "Advance State (${lot.status})",
                onActionClick = { onAdvanceState(lot.id, lot.status) },
                modifier = Modifier.padding(vertical = 6.dp)
            )
        }
    }
}
