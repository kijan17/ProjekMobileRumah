package com.example.dzaki_3tia.catatan

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dzaki_3tia.data.entity.CatatanLayananEntity
import com.example.dzaki_3tia.databinding.ItemCatatanBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CatatanAdapter(
    private val listCatatan: List<CatatanLayananEntity>,
    private val onCall: (CatatanLayananEntity) -> Unit,
    private val onDelete: (CatatanLayananEntity) -> Unit
) : RecyclerView.Adapter<CatatanAdapter.CatatanViewHolder>() {

    class CatatanViewHolder(val binding: ItemCatatanBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatatanViewHolder {
        val binding = ItemCatatanBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CatatanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatatanViewHolder, position: Int) {
        val item = listCatatan[position]
        with(holder.binding) {
            tvKategori.text = item.kategori
            tvNamaLayanan.text = item.namaLayanan
            tvNomorTelepon.text = item.nomorTelepon
            tvCatatan.text = item.catatan

            btnCall.setOnClickListener {
                onCall(item)
            }

            btnDelete.setOnClickListener {
                MaterialAlertDialogBuilder(holder.itemView.context)
                    .setTitle("Hapus Catatan")
                    .setMessage("Yakin ingin menghapus kontak/catatan \"${item.namaLayanan}\"?")
                    .setPositiveButton("Ya") { _, _ -> onDelete(item) }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        }
    }

    override fun getItemCount(): Int = listCatatan.size
}