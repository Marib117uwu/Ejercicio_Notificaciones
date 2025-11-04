package mx.edu.utng.mrt.notificaciones.data

import androidx.core.app.NotificationCompat
import mx.edu.utng.mrt.notificaciones.domain.models.NotificationCategory
import mx.edu.utng.mrt.notificaciones.domain.models.NotificationMessage

class NotificationRepository {
    private val messages = listOf(
        NotificationMessage(1, "¡Hora de brillar!", "Tu cerebro está listo para absorber conocimiento.", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.MOTIVATION),
        NotificationMessage(2, "¿Olvidaste tu estudio?", "¡Tu cerebro te está pidiendo ayuda!", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.REMINDER),
        NotificationMessage(3, "¡Pausa para el éxito!", "Unos minutos de estudio hoy = Un futuro brillante mañana.", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.MOTIVATION),
        NotificationMessage(4, "¡Alerta de genio!", "Tu yo del futuro te agradecerá este momento de estudio.", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.WARNING),
        NotificationMessage(5, "Momento de superación", "Cada página que lees te acerca más a tus metas. ¡Vamos!", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.ACHIEVEMENT),
        NotificationMessage(6, "¡Tu mente tiene hambre!", "Aliméntala con conocimiento delicioso.", "", NotificationCompat.PRIORITY_HIGH, NotificationCategory.TIP)
    )

    fun getRandomMessage(): NotificationMessage = messages.random()
    fun getMessagesByCategory(category: NotificationCategory) = messages.filter { it.category == category }
}