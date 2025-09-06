package com.turis.lab.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.turis.lab.domain.model.NotificationType

@Composable
fun NotificationFilters(
    selected: NotificationType?,
    onSelect: (NotificationType) -> Unit,
    modifier: Modifier = Modifier
) {
    SectionHeader(text = "Tipos de notificaciones", padding = PaddingValues(16.dp, 12.dp, 16.dp, 8.dp))
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FilterChipItem(
            label = "Informativas",
            active = selected == NotificationType.INFO,
            onClick = { onSelect(NotificationType.INFO) }
        )
        FilterChipItem(
            label = "Capacitaciones",
            active = selected == NotificationType.TRAINING,
            onClick = { onSelect(NotificationType.TRAINING) }
        )
    }
}

@Composable
private fun FilterChipItem(label: String, active: Boolean, onClick: () -> Unit) {
    val colors = AssistChipDefaults.assistChipColors(
        containerColor = if (active) MaterialTheme.colorScheme.secondaryContainer
        else MaterialTheme.colorScheme.surface,
        labelColor = if (active) MaterialTheme.colorScheme.onSecondaryContainer
        else MaterialTheme.colorScheme.onSurface
    )
    AssistChip(
        onClick = onClick,
        label = { Text(if (active) "✓  $label" else label) }, // check sin depender de icons
        colors = colors
    )
}

@Composable
fun SectionHeader(text: String, padding: PaddingValues = PaddingValues(16.dp)) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .fillMaxWidth()
            .padding(padding)
    )
}
