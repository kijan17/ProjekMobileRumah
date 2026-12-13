package com.example.dzaki_3tia.info

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.dzaki_3tia.data.api.RetrofitClient
import com.example.dzaki_3tia.databinding.ActivityInfoKotaFormBinding
import kotlinx.coroutines.launch

class InfoKotaFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityInfoKotaFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val infoId = intent.getLongExtra("id", 0)

        binding.toolbar.title = if (isEdit) "Edit Info Kota" else "Tambah Info Kota"
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnSaveInfo.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etKategori.setText(intent.getStringExtra("kategori"))
            binding.etIsi.setText(intent.getStringExtra("isi"))
        }

        binding.btnSaveInfo.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val kategori = binding.etKategori.text.toString().trim()
            val isi = binding.etIsi.text.toString().trim()

            if (judul.isBlank() || kategori.isBlank() || isi.isBlank()) {
                Toast.makeText(this, "Isi semua kolom terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = mapOf(
                "judul" to judul,
                "kategori" to kategori,
                "isi" to isi
            )

            binding.btnSaveInfo.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.service
                    val response = if (isEdit) {
                        api.editInfo(RetrofitClient.API_KEY, "eq.$infoId", data)
                    } else {
                        api.addInfo(RetrofitClient.API_KEY, data)
                    }

                    if (response.isSuccessful) {
                        val pesan = if (isEdit) "Info berhasil diperbarui" else "Info berhasil ditambahkan"
                        Toast.makeText(this@InfoKotaFormActivity, pesan, Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(
                            this@InfoKotaFormActivity,
                            "Gagal: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        this@InfoKotaFormActivity,
                        "${e.javaClass.simpleName}: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
                binding.btnSaveInfo.isEnabled = true
            }
        }
    }
}