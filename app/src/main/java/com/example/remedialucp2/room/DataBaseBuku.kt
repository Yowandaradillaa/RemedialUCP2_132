package com.example.remedialucp2.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myroom.room.BukuDao

@Database(entities = [Buku::class, Kategori::class, Penulis::class, BukuPenulis::class, AuditLog::class], version = 1, exportSchema = false)
abstract class DataBaseBuku : RoomDatabase() {
    abstract fun bukuDao(): BukuDao
    companion object {
        @Volatile private var Instance: DataBaseBuku? = null
        fun getDatabase(context: Context): DataBaseBuku {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, DataBaseBuku::class.java, "buku_database").build().also { Instance = it }
            }
        }
    }
}