package com.example.myroom.room

import androidx.room.*
import com.example.remedialucp2.room.AuditLog
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBuku(buku: Buku)

    @Update
    suspend fun updateBuku(buku: Buku)

    @Query("SELECT * FROM buku WHERE isDeleted = 0")
    fun getAllBuku(): Flow<List<Buku>>

    @Query("""
        WITH RECURSIVE sub_kategori AS (
            SELECT id FROM kategori WHERE id = :rootId
            UNION ALL
            SELECT k.id FROM kategori k JOIN sub_kategori sk ON k.parentId = sk.id
        )
        SELECT * FROM buku WHERE kategoriId IN sub_kategori AND isDeleted = 0
    """)
    fun getBukuRecursive(rootId: Int): Flow<List<Buku>>

    @Query("SELECT COUNT(*) FROM buku WHERE kategoriId = :katId AND status = 'Dipinjam' AND isDeleted = 0")
    suspend fun cekBukuDipinjam(katId: Int): Int

    @Transaction
    suspend fun deleteKategoriAman(katId: Int, hapusBuku: Boolean) {
        if (cekBukuDipinjam(katId) > 0) throw Exception("Gagal: Ada buku dipinjam!")

        if (hapusBuku) {
            @Query("UPDATE buku SET isDeleted = 1 WHERE kategoriId = :katId")
            updateSoftDelete(katId)
        } else {
            @Query("UPDATE buku SET kategoriId = NULL WHERE kategoriId = :katId")
            updateSetNull(katId)
        }
        @Query("DELETE FROM kategori WHERE id = :katId")
        deleteKat(katId)
    }

    @Query("UPDATE buku SET isDeleted = 1 WHERE kategoriId = :katId")
    suspend fun updateSoftDelete(katId: Int)

    @Query("UPDATE buku SET kategoriId = NULL WHERE kategoriId = :katId")
    suspend fun updateSetNull(katId: Int)

    @Query("DELETE FROM kategori WHERE id = :katId")
    suspend fun deleteKat(katId: Int)

    @Insert
    suspend fun logAudit(log: AuditLog)
}