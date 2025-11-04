package mx.edu.utng.mrt.notificaciones.utils

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mx.edu.utng.mrt.notificaciones.MainActivity
import mx.edu.utng.mrt.notificaciones.R
import mx.edu.utng.mrt.notificaciones.data.NotificationRepository
import mx.edu.utng.mrt.notificaciones.domain.models.NotificationMessage
import mx.edu.utng.mrt.notificaciones.domain.models.NotificationCategory

class AppNotificationManager(private val context: Context) {
    private val repository = NotificationRepository()

    fun sendNotification(notificationMessage: NotificationMessage) {
        if (!checkPermission()) return

        val intent = Intent(context, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(notificationMessage.title)
            .setContentText(notificationMessage.message)
            .setPriority(notificationMessage.priority)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        NotificationManagerCompat.from(context).notify(notificationMessage.id, notification)
    }

    fun sendRandomNotification() {
        sendNotification(repository.getRandomMessage())
    }

    fun sendByCategory(category: NotificationCategory) {
        val list = repository.getMessagesByCategory(category)
        if (list.isNotEmpty()) sendNotification(list.random())
    }

    private fun checkPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        } else true
    }
}