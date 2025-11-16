package com.app.mymo.presentation.screens.notifications

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotificationsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Notificaciones",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        val notifications = listOf(
            NotificationItem("Nueva actualización disponible", "Hace 2 horas", Icons.Default.Update),
            NotificationItem("Mensaje recibido", "Hace 5 horas", Icons.AutoMirrored.Filled.Message),
            NotificationItem("Recordatorio", "Ayer", Icons.Default.Schedule),
            NotificationItem("Nuevo seguidor", "Hace 2 días", Icons.Default.PersonAdd)
        )

        notifications.forEach { notification ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                ListItem(
                    headlineContent = { Text(notification.title) },
                    supportingContent = { Text(notification.time) },
                    leadingContent = {
                        Icon(
                            imageVector = notification.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                )
            }
        }
    }
}

data class NotificationItem(
    val title: String,
    val time: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
