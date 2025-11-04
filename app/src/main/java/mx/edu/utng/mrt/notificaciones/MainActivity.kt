package mx.edu.utng.mrt.notificaciones

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import mx.edu.utng.mrt.notificaciones.utils.AppNotificationManager
import mx.edu.utng.mrt.notificaciones.utils.NotificationHelper
import mx.edu.utng.mrt.notificaciones.domain.models.NotificationCategory

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        println(if (isGranted) "Permiso concedido" else "Permiso denegado")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NotificationHelper.createNotificationChannel(this)
        askNotificationPermission()

        setContent {
            NotificacionesApp()
        }
    }

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    @Composable
    fun NotificacionesApp() {
        val notificationManager = remember { AppNotificationManager(this) }
        var count by remember { mutableStateOf(0) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Notificaciones con Jetpack Compose", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                Button(onClick = {
                    notificationManager.sendRandomNotification()
                    count++
                }) {
                    Text("Enviar notificación aleatoria")
                }
                Spacer(Modifier.height(16.dp))
                Button(onClick = {
                    notificationManager.sendByCategory(NotificationCategory.MOTIVATION)
                    count++
                }) {
                    Text("Enviar motivación")
                }
                Spacer(Modifier.height(24.dp))
                Text("Enviadas: $count", fontSize = 18.sp)
            }
        }
    }
}