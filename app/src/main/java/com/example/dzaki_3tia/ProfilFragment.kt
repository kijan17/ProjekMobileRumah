package com.example.dzaki_3tia

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.dzaki_3tia.databinding.FragmentProfilBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.tabs.TabLayoutMediator

class ProfilFragment : Fragment() {
    private var _binding: FragmentProfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("user_pref", Context.MODE_PRIVATE)
        val username = sharedPref.getString("username", "Warga")
            ?.takeIf { it.isNotBlank() } ?: "Warga"

        // 1. Tampilkan nama pengguna dinamis sesuai sesi login
        binding.tvNamaProfil.text = username

        // 2. Aksi Tombol Logout dengan dialog konfirmasi
        binding.btnLogout.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin keluar dari akun $username?")
                .setNegativeButton("Batal", null)
                .setPositiveButton("Logout") { _, _ ->
                    sharedPref.edit().clear().apply()
                    startActivity(Intent(requireContext(), LoginActivity::class.java))
                    requireActivity().finish()
                }
                .show()
        }

        // 3. Pasang Adapter ViewPager
        val tabsAdapter = ProfilTabsAdapter(this)
        binding.viewPagerProfil.adapter = tabsAdapter

        // 4. Hubungkan TabLayout & ViewPager2 (Sesuai Modul P10)
        TabLayoutMediator(binding.tabLayoutProfil, binding.viewPagerProfil) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Kontak & Portal"
                    val badge = tab.getOrCreateBadge()
                    badge.isVisible = true
                    badge.number = 4 // Jumlah kontak penting
                }
                1 -> tab.text = "Info Aplikasi"
            }
        }.attach()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
