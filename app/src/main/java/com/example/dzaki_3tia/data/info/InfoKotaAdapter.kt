package com.example.dzaki_3tia.info

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dzaki_3tia.data.model.InfoKota
import com.example.dzaki_3tia.databinding.ItemInfoKotaBinding

class InfoKotaAdapter(
    private val onEdit: (InfoKota) -> Unit,
    private val onDelete: (InfoKota) -> Unit
) : RecyclerView.Adapter<InfoKotaAdapter.InfoViewHolder>() {

    private val items = mutableListOf<InfoKota>()

    class InfoViewHolder(val binding: ItemInfoKotaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InfoViewHolder {
        val binding = ItemInfoKotaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return InfoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InfoViewHolder, position: Int) {
        val info = items[position]
        with(holder.binding) {
            tvKategori.text = info.kategori
            tvJudul.text = info.judul
            tvIsi.text = info.isi
            btnEdit.setOnClickListener { onEdit(info) }
            btnDelete.setOnClickListener { onDelete(info) }
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateInfo(newItems: List<InfoKota>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}