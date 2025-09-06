package com.turis.lab.domain.model

import java.time.LocalDateTime

enum class NotificationType { INFO, TRAINING }

data class AppNotification(
    val id: Long,
    val type: NotificationType,
    val title: String,
    val body: String,
    val dateTime: LocalDateTime
)
