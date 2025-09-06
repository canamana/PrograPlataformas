package com.turis.lab.data

import com.turis.lab.domain.model.AppNotification
import com.turis.lab.domain.model.NotificationType
import java.time.LocalDateTime
import kotlin.random.Random

object FakeSource {
    fun generateFakeNotifications(): List<AppNotification> {
        val now = LocalDateTime.now()
        val list = mutableListOf<AppNotification>()
        var id = 1L

        repeat(25) {
            list += AppNotification(
                id = id++,
                type = NotificationType.INFO,
                title = "Nueva versión disponible",
                body = "La app se actualizó a v1.${Random.nextInt(0,9)}.${Random.nextInt(0,9)}. Ve a PlayStore.",
                dateTime = now.minusDays(Random.nextLong(1, 30)).withHour(19).withMinute(20)
            )
        }
        repeat(25) {
            list += AppNotification(
                id = id++,
                type = NotificationType.TRAINING,
                title = "Nueva capacitación",
                body = "Capacitación el ${Random.nextInt(10,28)} de ago. No faltes.",
                dateTime = now.minusDays(Random.nextLong(1, 30)).withHour(15).withMinute(30)
            )
        }
        return list.sortedByDescending { it.dateTime }
    }
}
