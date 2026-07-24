package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TradieGreenPrimary

@Composable
fun OfflineSyncBanner(
    isOffline: Boolean,
    pendingSyncCount: Int,
    onToggleOffline: () -> Unit,
    onManualSync: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isOffline) Color(0xFFFEF3C7) else Color(0xFFDDE5D5)
    val textColor = if (isOffline) Color(0xFF92400E) else Color(0xFF1D3700)
    val borderColor = if (isOffline) Color(0xFFFDE68A) else Color(0xFFB7CC9E)
    val icon = if (isOffline) Icons.Default.CloudOff else Icons.Default.CloudDone

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(CircleShape)
            .background(bgColor)
            .border(1.dp, borderColor, CircleShape)
            .clickable { onToggleOffline() }
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = "Sync Status",
                    tint = textColor,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = if (isOffline) {
                        "OFFLINE MODE: $pendingSyncCount queued locally"
                    } else {
                        "ONLINE • Auto-Sync Active (PostgreSQL)"
                    },
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )
            }

            if (isOffline && pendingSyncCount > 0) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clickable { onManualSync() }
                        .padding(2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Sync,
                        contentDescription = "Sync Now",
                        tint = textColor,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "SYNC NOW",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                }
            } else {
                Text(
                    text = if (isOffline) "Tap to Connect" else "Simulate Offline",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = textColor.copy(alpha = 0.8f)
                )
            }
        }
    }
}

