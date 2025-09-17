package com.ehika.kaknowandanswer.rv.model

class Notification_model {

    private var NotificationTitle: String = ""
    private var NotificationDescription: String = ""

    constructor()

    constructor(
        NotificationTitle: String,
        NotificationDescription: String
    ){
        this.NotificationTitle = NotificationTitle
        this.NotificationDescription = NotificationDescription
    }

    fun getNotificationTitle(): String{
        return NotificationTitle
    }

    fun setNotificationTitle(NotificationTitle: String){
        this.NotificationTitle = NotificationTitle
    }

    fun getNotificationDescription(): String{
        return NotificationDescription
    }

    fun setNotificationDescription(NotificationDescription: String){
        this.NotificationDescription = NotificationDescription
    }

}