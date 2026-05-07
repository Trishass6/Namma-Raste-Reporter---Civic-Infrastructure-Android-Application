package com.nammaraste.reporter

import android.app.Application
import com.nammaraste.reporter.data.db.AppDatabase
import com.nammaraste.reporter.data.repository.ComplaintRepository
import com.nammaraste.reporter.data.repository.UserRepository

class NammaRasteApp : Application() {

    val database by lazy { AppDatabase.getInstance(this) }
    val complaintRepository by lazy { ComplaintRepository(database.complaintDao()) }
    val userRepository by lazy { UserRepository(database.userDao()) }
}
