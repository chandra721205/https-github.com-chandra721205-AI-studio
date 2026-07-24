package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Receipt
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
import com.example.data.local.PendingBillEntity
import com.example.ui.components.StatusBadge
import com.example.ui.theme.TradieGreenPrimary

@Composable
fun CommissionAgentConsoleScreen(
    bills: List<PendingBillEntity>,
    onApproveBill: (billId: String) -> Unit,
    onDiscountBillWithOtp: (billId: String, producerName: String, amount: Double) -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Bills & Settlement, 1: Producer Ledger, 2: Bill Discounting

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.BusinessCenter, contentDescription = "Console", tint = TradieGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Commission Agent Back-Office Console",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Text(
            text = "Manage live deals pipeline, producer ledgers, billing approval, and bill discounting liquidity.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Split View Navigation Tabs
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Pending Bills", fontWeight = FontWeight.Bold, fontSize = 13.sp) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Producer Ledger", fontWeight = FontWeight.Bold, fontSize = 13.sp) }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("Bill Discounting", fontWeight = FontWeight.Bold, fontSize = 13.sp) }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        when (selectedTab) {
            0 -> {
                // Pending Bills Database View
                Text(text = "Pending Bills Database & Authorization", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(bills) { bill ->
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
                                        Text(text = bill.billId, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
                                        Text(text = "Lot Ref: ${bill.lotId}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    StatusBadge(status = bill.status)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "Producer: ${bill.producerName}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                    Text(text = "Buyer: ${bill.buyerRank}", fontSize = 13.sp, color = Color(0xFF2563EB), fontWeight = FontWeight.Bold)
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                                        .padding(10.dp)
                                ) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("Gross Lot Value:", fontSize = 12.sp)
                                        Text("₹${bill.grossAmount.toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("Advances & Expenses Deducted:", fontSize = 12.sp)
                                        Text("- ₹${bill.advancesDeducted.toInt()}", fontSize = 12.sp, color = Color(0xFFDC2626))
                                    }
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("Net Payable to Producer:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("₹${bill.netPayable.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = TradieGreenPrimary)
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                if (bill.status == "PENDING_APPROVAL") {
                                    Button(
                                        onClick = { onApproveBill(bill.billId) },
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = TradieGreenPrimary)
                                    ) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = "Approve", modifier = Modifier.padding(end = 4.dp))
                                        Text("Approve Bill & Post to Settlement Ledger", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    }
                                } else {
                                    Text(text = "✓ Authorized & Recorded in Audit Trail", fontSize = 12.sp, color = Color(0xFF16A34A), fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                // Producer Ledger View
                Text(text = "Producer Running Ledger & Stock Registers", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = "Account Holder: Ramesh Kumar (Guntur)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text(text = "Mandi Agent License: AP-GNT-CA-4481", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Stock Received", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("100 Bags (42 Q)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Column {
                                Text("Advances Issued", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("₹25,000", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFFDC2626))
                            }
                            Column {
                                Text("Running Balance", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("₹798,200", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = TradieGreenPrimary)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(text = "Recent Ledger Statements:", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "• 15 Jul 2026: Stock Deposit LOT-2026-CHIL-9842 (+100 Bags)", fontSize = 12.sp)
                        Text(text = "• 16 Jul 2026: Cultivation Advance Disbursed (-₹25,000)", fontSize = 12.sp, color = Color(0xFFDC2626))
                        Text(text = "• 23 Jul 2026: Winning Bid Confirmed (+₹823,200)", fontSize = 12.sp, color = Color(0xFF16A34A))
                    }
                }
            }

            2 -> {
                // Bill Discounting View
                Text(text = "Bill Discounting & Instant Liquidity Offers", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(text = "Convert 15-30 day buyer credit bills into immediate bank cash for instant producer payment.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(10.dp))

                bills.filter { it.status == "APPROVED" || it.status == "DISCOUNTED" }.forEach { b ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Eligible Bill: ${b.billId}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                StatusBadge(status = b.status)
                            }
                            Text(text = "Producer: ${b.producerName} | Net Value: ₹${b.netPayable.toInt()}", fontSize = 12.sp)

                            Spacer(modifier = Modifier.height(10.dp))

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFEF3C7), RoundedCornerShape(10.dp))
                                    .padding(10.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.AccountBalance, contentDescription = "NBFC", tint = Color(0xFFB45309))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = "NABARD / SBI Agri Discounting Offer:", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFFB45309))
                                }
                                Text(text = "• Discount Rate: 0.85% for 15 days tenure", fontSize = 12.sp, color = Color(0xFF92400E))
                                Text(text = "• Immediate Liquidity Released: ₹${(b.netPayable * 0.9915).toInt()}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF92400E))
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            if (b.status != "DISCOUNTED") {
                                Button(
                                    onClick = { onDiscountBillWithOtp(b.billId, b.producerName, b.netPayable) },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706))
                                ) {
                                    Icon(Icons.Default.MonetizationOn, contentDescription = "Discount", modifier = Modifier.padding(end = 4.dp))
                                    Text("Execute Bill Discounting (Two-Tier OTP)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                }
                            } else {
                                Text(text = "✓ Funds Disbursed via NBFC Discounting", fontWeight = FontWeight.Bold, color = Color(0xFF16A34A), fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
