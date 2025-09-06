package com.turis.lab.data

import com.turis.lab.domain.model.AppNotification

interface NotificationRepository {
    fun load(): List<AppNotification>
}

class DefaultNotificationRepository : NotificationRepository {
    override fun load(): List<AppNotification> = FakeSource.generateFakeNotifications()
}
