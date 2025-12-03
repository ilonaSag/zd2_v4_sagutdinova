package com.example.zd2_v4_sagutdinova

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context

@Database(entities = [Task::class], version = 1)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        private var database: TaskDatabase? = null

        fun getDatabase(context: Context): TaskDatabase {
            if (database == null) {
                database = Room.databaseBuilder(
                    context,
                    TaskDatabase::class.java,
                    "task_database"
                ).allowMainThreadQueries()
                    .build()
            }
            return database!!
        }
    }
}