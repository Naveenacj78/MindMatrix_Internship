package com.example.shale_nammapride

import android.app.Application
import com.google.firebase.database.FirebaseDatabase

class ShaleApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Enable Firebase Offline Persistence
        FirebaseDatabase.getInstance().setPersistenceEnabled(true)
    }
}
