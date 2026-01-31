package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(tableName = "kategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama: String,
    val parentId: Int? = null // Untuk hierarki
)

@Entity(tableName = "penulis")
data class Penulis(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nama: String
)

@Entity(
    tableName = "buku",
    foreignKeys = [
        ForeignKey(entity = Kategori::class, parentColumns = ["id"], childColumns = ["kategoriId"], onDelete = ForeignKey.SET_NULL)
    ]
)
data class Buku(
    @PrimaryKey val idBuku: String, // ID Fisik Unik
    val judul: String,
    val kategoriId: Int?,
    val status: String = "Tersedia", // Tersedia / Dipinjam
    val isDeleted: Boolean = false // Soft Delete
)

@Entity(tableName = "buku_penulis", primaryKeys = ["idBuku", "idPenulis"])
data class BukuPenulis(val idBuku: String, val idPenulis: Int)

@Entity(tableName = "audit_log")
data class AuditLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val action: String,
    val detail: String,
    val timestamp: Long = System.currentTimeMillis()
)
