package com.example.dzaki_3tia.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "catatan_layanan")
data class CatatanLayananEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaLayanan: String,
    val kategori: String,
    val nomorTelepon: String,
    val catatan: String,
    val createdAt: Long = System.currentTimeMillis()
)