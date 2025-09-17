package com.ehika.kaknowandanswer.utils

import android.app.Application
import com.google.firebase.database.FirebaseDatabase


class FirebaseLoadOldData : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseDatabase.getInstance().setPersistenceEnabled(true)
    }
}