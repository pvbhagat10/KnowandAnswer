package com.ehika.ehi.PushNotifications
/**
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import com.ehika.ehi.fragments.mainActivity.NotificationFragment
import com.ehika.ehi.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

const val channelId = "notification_channel"
const val channelName = "com.ehika.ehi.PushNotifications"

class MyFirebaseMessagingService : FirebaseMessagingService() {

    //show the notification
    override fun onMessageReceived(remoteMessage: RemoteMessage) {

        if (remoteMessage.getNotification() != null){
            generateNotification(remoteMessage.notification!!.title!!,
                remoteMessage.notification!!.body!!
            )
        }

    }

    //attach the notification with custom layout
    fun getRemoteView(title_notification: String, description_notification: String): RemoteViews{
        val remoteView = RemoteViews("com.ehika.ehi.PushNotifications", R.layout.notification_layout)

        remoteView.setTextViewText(R.id.tile_notification, title_notification)
        remoteView.setTextViewText(R.id.description_notification, description_notification)

        return remoteView
    }


    //generate the notification
    fun generateNotification(title_notification: String, description_notification: String) {

        val intent = Intent(this, NotificationFragment::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)

        val pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_ONE_SHOT)

        var builder: NotificationCompat.Builder =
            NotificationCompat.Builder(applicationContext, channelId)
                .setSmallIcon(R.drawable.ic_profile)
                .setAutoCancel(true)
                .setVibrate(longArrayOf(1000, 1000, 1000, 1000))
                .setOnlyAlertOnce(true).setContentIntent(pendingIntent)

        builder = builder.setContent(getRemoteView(title_notification, description_notification))

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val notificationChannel = NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH)
            notificationManager.createNotificationChannel(notificationChannel)
        }

        notificationManager.notify(0, builder.build())
    }
}*/