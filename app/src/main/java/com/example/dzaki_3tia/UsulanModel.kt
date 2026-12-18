package com.example.dzaki_3tia

import androidx.annotation.DrawableRes

data class UsulanModel(
    val judul: String,
    val deskripsi: String,
    val tanggal: String, // Label singkat nomor telepon atau tautan portal
    @param:DrawableRes val iconResId: Int,
    val bgColorHex: String,
    val tintColorHex: String,
    val actionUrl: String // Berisi format "tel:..." atau "https://..."
)
