package com.example.dzaki_3tia.catatan

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.dzaki_3tia.data.AppDatabase
import com.example.dzaki_3tia.data.entity.CatatanLayananEntity
import com.example.dzaki_3tia.databinding.ActivityCatatanFormBinding
import kotlinx.coroutines.launch

class CatatanFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatatanFormBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCatatanFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Tombol kembali di Toolbar
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        db = AppDatabase.getInstance(this)

        binding.btnSaveCatatan.setOnClickListener {
            val namaLayanan = binding.etNamaLayanan.text.toString().trim()
            val kategori = binding.etKategori.text.toString().trim()
            val nomorTelepon = binding.etNomorTelepon.text.toString().trim()
            val catatan = binding.etCatatan.text.toString().trim()

            if (namaLayanan.isBlank() || kategori.isBlank() || nomorTelepon.isBlank() || catatan.isBlank()) {
                Toast.makeText(this, "Isi semua kolom terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSaveCatatan.isEnabled = false

            lifecycleScope.launch {
                try {
                    db.catatanLayananDao().insert(
                        CatatanLayananEntity(
                            namaLayanan = namaLayanan,
                            kategori = kategori,
                            nomorTelepon = nomorTelepon,
                            catatan = catatan
                        )
                    )
                    Toast.makeText(this@CatatanFormActivity, "Berhasil disimpan", Toast.LENGTH_SHORT).show()
                    finish()
                } catch (e: Exception) {
                    binding.btnSaveCatatan.isEnabled = true
                    Toast.makeText(
                        this@CatatanFormActivity,
                        "Gagal menyimpan data",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}