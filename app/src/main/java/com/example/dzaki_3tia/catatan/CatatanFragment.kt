package com.example.dzaki_3tia.catatan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dzaki_3tia.data.AppDatabase
import com.example.dzaki_3tia.data.entity.CatatanLayananEntity
import com.example.dzaki_3tia.databinding.FragmentCatatanBinding
import kotlinx.coroutines.launch

class CatatanFragment : Fragment() {

    private var _binding: FragmentCatatanBinding? = null
    private val binding get() = _binding!!

    private lateinit var db: AppDatabase
    private lateinit var adapter: CatatanAdapter
    private val listCatatan = mutableListOf<CatatanLayananEntity>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatatanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getInstance(requireContext())

        adapter = CatatanAdapter(
            listCatatan = listCatatan,
            onCall = { item ->
                val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse(  "tel:${item.nomorTelepon}"))
                startActivity(dialIntent)
            },
            onDelete = { item ->
                deleteCatatan(item)
            }
        )

        binding.rvCatatan.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCatatan.adapter = adapter

        binding.fabAddCatatan.setOnClickListener {
            startActivity(Intent(requireContext(), CatatanFormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            fetchCatatan()
        }
    }

    private fun fetchCatatan() {
        viewLifecycleOwner.lifecycleScope.launch {
            val result = db.catatanLayananDao().getAll()
            listCatatan.clear()
            listCatatan.addAll(result)
            adapter.notifyDataSetChanged()

            // Tampilkan teks kosong jika database belum ada data
            binding.tvEmptyState.visibility = if (listCatatan.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun deleteCatatan(item: CatatanLayananEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            db.catatanLayananDao().delete(item)
            fetchCatatan()
        }
    }

    override fun onDestroyView() {
        binding.rvCatatan.adapter = null
        _binding = null
        super.onDestroyView()
    }
}