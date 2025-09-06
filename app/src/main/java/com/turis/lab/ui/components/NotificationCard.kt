package com.turis.lab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.turis.lab.domain.model.AppNotification
import com.turis.lab.domain.model.NotificationType
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun NotificationCard(item: AppNotification, modifier: Modifier = Modifier) {
    val container = MaterialTheme.colorScheme.surfaceContainer
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = container),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            val bg = when (item.type) {
                NotificationType.INFO -> MaterialTheme.colorScheme.tertiaryContainer
                NotificationType.TRAINING -> MaterialTheme.colorScheme.secondaryContainer
            }
            val fg = when (item.type) {
                NotificationType.INFO -> MaterialTheme.colorScheme.onTertiaryContainer
                NotificationType.TRAINING -> MaterialTheme.colorScheme.onSecondaryContainer
            }

            // “icono” circular con emoji, evita dependencia de icons-extended
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(bg)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                val symbol = when (item.type) {
                    NotificationType.INFO -> "🔔"
                    NotificationType.TRAINING -> "🎓"
                }
                Text(symbol, color = fg, style = MaterialTheme.typography.titleMedium)
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium
                    )
                    val fmt = DateTimeFormatter.ofPattern("d MMM • h:mm a", Locale("es"))
                    Text(
                        text = item.dateTime.format(fmt).lowercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = item.body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
