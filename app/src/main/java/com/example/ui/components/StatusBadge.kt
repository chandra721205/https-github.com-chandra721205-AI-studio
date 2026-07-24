package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TradieBlueContainer
import com.example.ui.theme.TradieBlueInfo
import com.example.ui.theme.TradieGreenBadgeBg
import com.example.ui.theme.TradieGreenBadgeBorder
import com.example.ui.theme.TradieGreenBadgeText
import com.example.ui.theme.TradieRedContainer
import com.example.ui.theme.TradieRedError

@Composable
fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val (bgColor, textColor, borderColor) = when (status.uppercase()) {
        "VERIFIED", "SETTLED", "APPROVED", "QUALITY_APPROVED", "PAID", "SOLD" -> {
            Triple(TradieGreenBadgeBg, TradieGreenBadgeText, TradieGreenBadgeBorder)
        }
        "DRAFT", "PENDING_REVIEW", "PENDING_APPROVAL", "AWAITING_SAMPLING", "AWAITING_WEIGHMENT" -> {
            Triple(Color(0xFFFEF3C7), Color(0xFF92400E), Color(0xFFFDE68A))
        }
        "DISPUTE", "MISMATCH", "OVERDUE", "FAILED", "REJECTED" -> {
            Triple(TradieRedContainer, TradieRedError, Color(0xFFFECACA))
        }
        "AUCTION_RUNNING", "READY_FOR_AUCTION", "TOKENIZED", "DISCOUNTED", "WINNER_CONFIRMED", "WEIGHED" -> {
            Triple(TradieBlueContainer, TradieBlueInfo, Color(0xFFBFDBFE))
        }
        else -> {
            Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, Color.Transparent)
        }
    }

    val labelText = status.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() }

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(bgColor)
            .border(1.dp, borderColor, CircleShape)
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        Text(
            text = labelText,
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

