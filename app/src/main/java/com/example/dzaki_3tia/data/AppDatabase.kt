package com.example.dzaki_3tia.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.dzaki_3tia.data.dao.CatatanLayananDao
import com.example.dzaki_3tia.data.entity.CatatanLayananEntity

@Database(
    entities = [CatatanLayananEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun catatanLayananDao(): CatatanLayananDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "civika_database"
                ).build().also { INSTANCE = it }
            }
    }
}