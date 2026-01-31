package com.example.remedialucp2.repositori

import com.example.myroom.room.*
import com.example.remedialucp2.room.AuditLog
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.Flow

interface RepositoriBuku {
    fun getAllBuku(): Flow<List<Buku>>
    suspend fun insertBuku(buku: Buku)
    suspend fun deleteKategoriAman(id: Int, hapusBuku: Boolean)
}

class OfflineRepositoriBuku(private val bukuDao: BukuDao) : RepositoriBuku {
    override fun getAllBuku(): Flow<List<Buku>> = bukuDao.getAllBuku()
    override suspend fun insertBuku(buku: Buku) {
        bukuDao.logAudit(AuditLog(action = "INSERT", detail = "Buku: ${buku.judul}"))
        bukuDao.insertBuku(buku)
    }
    override suspend fun deleteKategoriAman(id: Int, hapusBuku: Boolean) = bukuDao.deleteKategoriAman(id, hapusBuku)
}