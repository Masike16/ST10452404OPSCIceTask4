package com.example.icetask4
/*
ST10452404
OPSC Ice Task 4
 */
import android.content.Context
import androidx.room.Room

object DatabaseBuilder {
    private var INSTANCE: AppDatabase? = null

    fun getInstance(context: Context): AppDatabase {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "login_db"
            ).build()
        }
        return INSTANCE!!
    }
}
