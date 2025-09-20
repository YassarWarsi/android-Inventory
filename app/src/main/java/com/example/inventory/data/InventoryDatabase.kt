package com.example.inventory.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Item::class], version = 1, exportSchema = false)
abstract class InventoryDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao         //By writing this, you’re telling Room: “This database uses ItemDao to interact with the items table. Please generate the real code for me.”

    companion object {
        @Volatile       // makes sure all threads see the latest value of Instance.
        private var Instance: InventoryDatabase? = null     // Instance → holds the one-and-only database object.
        fun getDatabase(context: Context): InventoryDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,                //context.applicationContext → ensures the database lives as long as the app, not just an Activity.
                    InventoryDatabase::class.java,
                    "item_database")
                    .fallbackToDestructiveMigration()       // reset if schema changes
                    .build()
                    .also { Instance = it }         // also = Kotlin scope function| .also { Instance = it } means: “After building the database, save it into Instance so we can reuse it later.”

            }
        }
    }

}