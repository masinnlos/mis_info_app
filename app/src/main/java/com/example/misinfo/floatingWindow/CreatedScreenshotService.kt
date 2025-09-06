package com.example.misinfo

import android.app.NotificationManager
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.net.toUri
import com.example.misinfo.utils.DeepLinksURI
import com.example.misinfo.utils.FloatingWindowNotificationChannel

//this is used to pop up a heads-up notification when a screenshot has been taken frm floating window mode
class CreatedScreenshotService(
    private val context: Context
) {
    private val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    fun showNotification(message: String, uri: String) {
        //this deeplink is used to accress the taken screenshot from a notifcation
        //by using its uri to redirect to expandedImageScreen
        val deepLinkIntent = Intent(
            Intent.ACTION_VIEW,
            "${DeepLinksURI}${uri}".toUri(),
            context,
            MainActivity::class.java
        )

        val deepLinkPendingIntent: PendingIntent? = TaskStackBuilder.create(context).run {
            addNextIntentWithParentStack(deepLinkIntent)
            getPendingIntent(0, PendingIntent.FLAG_IMMUTABLE)
        }

        val notification = NotificationCompat.Builder(context, FloatingWindowNotificationChannel)
            .setSmallIcon(R.drawable.ic_baseline_send_24)
            .setContentTitle("Notification")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .addAction(
                R.drawable.ic_baseline_zoom_out_map_24,
                "Open Screenshot",
                deepLinkPendingIntent
            )
            .build()

        notificationManager.notify(1, notification)
    }
}