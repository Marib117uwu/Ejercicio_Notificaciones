package mx.edu.utng.mrt.notificaciones.domain.models

import androidx.core.app.NotificationCompat

data class NotificationMessage(
    val id: Int,
    val title: String,
    val message: String,
    val emoji: String = "",
    val priority: Int = NotificationCompat.PRIORITY_HIGH,
    val category: NotificationCategory = NotificationCategory.REMINDER
)