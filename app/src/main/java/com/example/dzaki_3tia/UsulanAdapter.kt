package com.example.dzaki_3tia

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dzaki_3tia.databinding.ItemUsulanBinding

class UsulanAdapter(
    private val usulanList: List<UsulanModel>,
    private val onItemClick: (UsulanModel) -> Unit
) : RecyclerView.Adapter<UsulanAdapter.UsulanViewHolder>() {

    inner class UsulanViewHolder(val binding: ItemUsulanBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsulanViewHolder {
        val binding = ItemUsulanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UsulanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UsulanViewHolder, position: Int) {
        val item = usulanList[position]
        with(holder.binding) {
            tvJudulUsulan.text = item.judul
            tvDeskripsiUsulan.text = item.deskripsi
            tvTanggalUsulan.text = item.tanggal

            iconContainer.setBackgroundColor(Color.parseColor(item.bgColorHex))
            imgUsulan.setImageResource(item.iconResId)
            imgUsulan.setColorFilter(Color.parseColor(item.tintColorHex))

            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount(): Int = usulanList.size
}
