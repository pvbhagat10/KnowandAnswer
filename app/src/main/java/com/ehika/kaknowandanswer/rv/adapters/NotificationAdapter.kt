package com.ehika.kaknowandanswer.rv.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.ehika.kaknowandanswer.R
import com.ehika.kaknowandanswer.rv.model.Notification_model

class NotificationAdapter(private var mContext: Context,
                          private var mnotifications: List<Notification_model>,
                          private var isFragmnet: Boolean = false
) : RecyclerView.Adapter<NotificationAdapter.ViewHolder>()  {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(mContext).inflate(R.layout.rv_notification_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val notifications = mnotifications[position]

        holder.notification_description.text = notifications.getNotificationDescription()
        holder.notification_title.text = notifications.getNotificationTitle()
       /** holder.cardViewNotification.setOnClickListener {
            val notificationData = Intent(mContext, Notification_Details_Activity::class.java)
            notificationData.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            notificationData.putExtra("notificationTitle", notifications.getNotificationTitle())
            notificationData.putExtra("notificationDescription", notifications.getNotificationDescription())
            mContext.startActivity(notificationData)
        }*/
    }

    override fun getItemCount(): Int {
        return mnotifications.size
    }



    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        var notification_title: TextView = itemView.findViewById(R.id.rv_notification_title)
        var notification_description: TextView = itemView.findViewById(R.id.rv_notification_description)
        var cardViewNotification: CardView = itemView.findViewById(R.id.cv_notification)

    }
}