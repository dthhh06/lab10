package com.dieuthao.lab10.data

import android.content.Context
import androidx.room.*

@Database(entities = [Item::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun dao(): ItemDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getDB(context: Context): AppDatabase {
            return INSTANCE ?: Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "inventory_db"
            ).build().also {
                INSTANCE = it
            }
        }
    }
}