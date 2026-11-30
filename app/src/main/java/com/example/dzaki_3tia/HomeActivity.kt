package com.example.dzaki_3tia

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.dzaki_3tia.databinding.ActivityHomeBinding
import com.example.dzaki_3tia.catatan.CatatanFragment
import com.example.dzaki_3tia.info.InfoKotaFragment

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        binding.bottomNavView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> { replaceFragment(HomeFragment()); true }
                R.id.nav_cari -> { replaceFragment(CariFragment()); true }
                R.id.nav_info -> { replaceFragment(InfoKotaFragment()); true }
                R.id.nav_catatan -> { replaceFragment(CatatanFragment()); true }
                R.id.nav_profil -> { replaceFragment(ProfilFragment()); true }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }

    // Fungsi bantuan agar dari halaman Home bisa pindah ke tab Cari
    fun pindahKeTabCari() {
        binding.bottomNavView.selectedItemId = R.id.nav_cari
    }
}