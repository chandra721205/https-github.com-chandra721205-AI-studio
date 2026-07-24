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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AccessMatrixEntity
import com.example.ui.theme.TradieGreenPrimary

@Composable
fun AdminAccessMatrixScreen(
    permissions: List<AccessMatrixEntity>,
    onUpdatePermission: (AccessMatrixEntity) -> Unit,
    onRectifyEntityWithJustification: (entityId: String, justification: String) -> Unit
) {
    var selectedRoleFilter by remember { mutableStateOf("Commission Agent") }
    val roles = listOf("Producer", "Commission Agent", "Buyer/Trader", "Storage Operator", "Admin")

    // Entity Rectification tool state
    var entityIdToRectify by remember { mutableStateOf("LOT-2026-CHIL-9842") }
    var mandatoryJustification by remember { mutableStateOf("Official court dispute settlement #2026-AP-441. Moisture recalibrated with certified lab report.") }
    var rectificationComplete by remember { mutableStateOf(false) }

    val filteredPermissions = permissions.filter { it.role == selectedRoleFilter }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AdminPanelSettings, contentDescription = "Access Control", tint = TradieGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Admin Access Control Matrix & Rectification",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Text(
            text = "Enterprise-grade Role × Module × Action matrix permissions & mandatory justification audit logger.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Role Filter Bar
        Text(text = "Select Workspace Role to Configure:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            roles.forEach { r ->
                val isSel = r == selectedRoleFilter
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            if (isSel) TradieGreenPrimary else MaterialTheme.colorScheme.surfaceVariant,
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { selectedRoleFilter = r }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = r.split("/")[0],
                        fontSize = 11.sp,
                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Grid Mapping Matrix Table
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "Role: $selectedRoleFilter Module Permissions",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Table Headers
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(6.dp))
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Module", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1.8f))
                    Text("Create", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    Text("View", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    Text("Edit", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    Text("Delete", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    Text("Approve", fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(6.dp))

                filteredPermissions.forEach { perm ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = perm.module,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1.8f)
                        )

                        Checkbox(
                            checked = perm.canCreate,
                            onCheckedChange = { onUpdatePermission(perm.copy(canCreate = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = TradieGreenPrimary),
                            modifier = Modifier.size(28.dp).weight(1f)
                        )

                        Checkbox(
                            checked = perm.canView,
                            onCheckedChange = { onUpdatePermission(perm.copy(canView = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = TradieGreenPrimary),
                            modifier = Modifier.size(28.dp).weight(1f)
                        )

                        Checkbox(
                            checked = perm.canEdit,
                            onCheckedChange = { onUpdatePermission(perm.copy(canEdit = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = TradieGreenPrimary),
                            modifier = Modifier.size(28.dp).weight(1f)
                        )

                        Checkbox(
                            checked = perm.canDelete,
                            onCheckedChange = { onUpdatePermission(perm.copy(canDelete = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = TradieGreenPrimary),
                            modifier = Modifier.size(28.dp).weight(1f)
                        )

                        Checkbox(
                            checked = perm.canApprove,
                            onCheckedChange = { onUpdatePermission(perm.copy(canApprove = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = TradieGreenPrimary),
                            modifier = Modifier.size(28.dp).weight(1f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Entity Rectification Tool with Mandatory Justification
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Edit, contentDescription = "Rectification", tint = Color(0xFFDC2626))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Entity Record Rectification Tool",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF991B1B)
                    )
                }

                Text(
                    text = "Soft-deletes & version history edits require mandatory legal/operational justification text logging into the immutable audit trail.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = entityIdToRectify,
                    onValueChange = { entityIdToRectify = it },
                    label = { Text("Target Entity / Record ID") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = mandatoryJustification,
                    onValueChange = { mandatoryJustification = it },
                    label = { Text("Mandatory Justification Text Field *") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (rectificationComplete) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFDCFCE7), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.History, contentDescription = "Audit Log", tint = Color(0xFF15803D))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Rectification logged to append-only audit_log! Version #2 created.",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }

                Button(
                    onClick = {
                        if (mandatoryJustification.isNotBlank()) {
                            rectificationComplete = true
                            onRectifyEntityWithJustification(entityIdToRectify, mandatoryJustification)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
                    enabled = mandatoryJustification.length > 10
                ) {
                    Icon(Icons.Default.Security, contentDescription = "Sign Audit", modifier = Modifier.padding(end = 6.dp))
                    Text("Execute Rectification & Log Audit Entry", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
