package com.example.dzaki_3tia.info

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dzaki_3tia.data.api.RetrofitClient
import com.example.dzaki_3tia.data.model.InfoKota
import com.example.dzaki_3tia.databinding.FragmentInfoKotaBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class InfoKotaFragment : Fragment() {

    private var _binding: FragmentInfoKotaBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: InfoKotaAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInfoKotaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.title = "Info Kota Pekanbaru"

        adapter = InfoKotaAdapter(
            onEdit = { info -> openForm(info) },
            onDelete = { info -> confirmDelete(info) }
        )

        binding.rvInfo.layoutManager = LinearLayoutManager(requireContext())
        binding.rvInfo.adapter = adapter

        binding.fabAddInfo.setOnClickListener {
            openForm()
        }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            loadInfo()
        }
    }

    private fun openForm(info: InfoKota? = null) {
        val intent = Intent(requireContext(), InfoKotaFormActivity::class.java)
        if (info != null) {
            intent.putExtra("id", info.id)
            intent.putExtra("judul", info.judul)
            intent.putExtra("kategori", info.kategori)
            intent.putExtra("isi", info.isi)
        }
        startActivity(intent)
    }

    private fun loadInfo() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val result = RetrofitClient.service.getInfo(RetrofitClient.API_KEY)
                if (_binding == null) return@launch
                adapter.updateInfo(result)
                binding.tvEmpty.isVisible = result.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal memuat info kota",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun confirmDelete(info: InfoKota) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Info")
            .setMessage("Yakin ingin menghapus info '${info.judul}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.service.deleteInfo(
                            RetrofitClient.API_KEY,
                            "eq.${info.id}"
                        )
                        if (response.isSuccessful) {
                            Toast.makeText(
                                requireContext(),
                                "Info berhasil dihapus",
                                Toast.LENGTH_SHORT
                            ).show()
                            loadInfo()
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Gagal: ${response.code()}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(
                            requireContext(),
                            "Koneksi gagal",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
            .show()
    }

    override fun onDestroyView() {
        binding.rvInfo.adapter = null
        _binding = null
        super.onDestroyView()
    }
}