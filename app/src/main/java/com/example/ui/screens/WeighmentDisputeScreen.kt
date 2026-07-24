package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TradieGreenPrimary

data class BagWeighment(val bagNum: Int, var deviceAWeight: Double, var deviceBWeight: Double)

@Composable
fun WeighmentDisputeScreen(
    onConfirmFinalWeighment: (totalWeightKg: Double) -> Unit
) {
    var deviceAPaired by remember { mutableStateOf(true) }
    var deviceBPaired by remember { mutableStateOf(true) }

    // Simulated 5 sample bags with Bag #3 deliberately introducing a mismatch for demonstration
    val bags = remember {
        mutableStateListOf(
            BagWeighment(1, 42.0, 42.0),
            BagWeighment(2, 42.5, 42.5),
            BagWeighment(3, 42.0, 43.5), // Mismatch!
            BagWeighment(4, 41.8, 41.8),
            BagWeighment(5, 42.2, 42.2)
        )
    }

    var mismatchDetected by remember { mutableStateOf(true) }
    var supervisorVerified by remember { mutableStateOf(false) }

    val totalWeightA = bags.sumOf { it.deviceAWeight }
    val totalWeightB = bags.sumOf { it.deviceBWeight }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Balance, contentDescription = "Weighment", tint = TradieGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Dual-Device Weighment & Dispute System",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Text(
            text = "Simultaneous independent weighing on paired bluetooth scale terminals to prevent weighment fraud.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Paired Device Status Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFDCFCE7)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Devices, contentDescription = "Device A", tint = Color(0xFF15803D))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Device A (Producer Terminal)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF15803D))
                    }
                    Text("BT Scale #8812 • PAIRED", fontSize = 11.sp, color = Color(0xFF166534))
                }
            }

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFDCFCE7)),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Devices, contentDescription = "Device B", tint = Color(0xFF15803D))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Device B (Agent Terminal)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF15803D))
                    }
                    Text("BT Scale #9041 • PAIRED", fontSize = 11.sp, color = Color(0xFF166534))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mismatch Error-State Banner Alert
        if (mismatchDetected && !supervisorVerified) {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Error, contentDescription = "Alert", tint = Color(0xFFDC2626))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("MISMATCH ALERT: Bag #3 Discrepancy", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF991B1B))
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Device A recorded 42.0 kg vs Device B recorded 43.5 kg (+1.5 kg difference). Weighment process paused automatically.",
                        fontSize = 12.sp,
                        color = Color(0xFF7F1D1D)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            // Supervisor re-weighs Bag 3 and reconciles to 42.0 kg
                            bags[2] = BagWeighment(3, 42.0, 42.0)
                            mismatchDetected = false
                            supervisorVerified = true
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626))
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Re-weigh", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Physical Re-Weigh & Reconcile Bag #3", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Bag Weighment Comparison Table
        Text(text = "Bag-by-Bag Dual Weighment Log:", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Bag #", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("Device A (kg)", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("Device B (kg)", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("Status", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(6.dp))

            bags.forEach { b ->
                val isDiff = Math.abs(b.deviceAWeight - b.deviceBWeight) > 0.1
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .background(
                            if (isDiff) Color(0xFFFEE2E2) else Color.Transparent,
                            RoundedCornerShape(6.dp)
                        )
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Bag #${b.bagNum}", fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text("${b.deviceAWeight} kg", fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text("${b.deviceBWeight} kg", fontSize = 13.sp, modifier = Modifier.weight(1f))
                    Text(
                        text = if (isDiff) "MISMATCH" else "MATCH",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDiff) Color(0xFFDC2626) else Color(0xFF16A34A),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Total Weight Summary
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Device A Total:", fontSize = 13.sp)
                    Text("$totalWeightA kg", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Device B Total:", fontSize = 13.sp)
                    Text("$totalWeightB kg", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { onConfirmFinalWeighment(totalWeightA) },
                    enabled = !mismatchDetected || supervisorVerified,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TradieGreenPrimary)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = "Confirm", modifier = Modifier.padding(end = 6.dp))
                    Text("Confirm Verified Final Weighment", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
