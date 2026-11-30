package com.example.dzaki_3tia.data.model

import com.google.gson.annotations.SerializedName

data class InfoKota(
    val id: Long,
    val judul: String,
    val kategori: String,
    val isi: String,
    @SerializedName("created_at")
    val createdAt: String? = null
)