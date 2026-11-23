package com.example.dzaki_3tia.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.dzaki_3tia.data.entity.CatatanLayananEntity

@Dao
interface CatatanLayananDao {
    @Query("SELECT * FROM catatan_layanan ORDER BY createdAt DESC")
    suspend fun getAll(): List<CatatanLayananEntity>

    @Insert
    suspend fun insert(catatan: CatatanLayananEntity)

    @Delete
    suspend fun delete(catatan: CatatanLayananEntity)
}