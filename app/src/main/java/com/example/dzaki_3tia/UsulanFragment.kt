package com.example.dzaki_3tia

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dzaki_3tia.databinding.FragmentUsulanBinding

class UsulanFragment : Fragment() {
    private var _binding: FragmentUsulanBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentUsulanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listKontakPenting = listOf(
            UsulanModel(
                judul = "Call Center Darurat 112",
                deskripsi = "Layanan panggilan darurat terpadu bebas pulsa 24 jam Pemerintah Kota Pekanbaru.",
                tanggal = "TELEPON: 112",
                iconResId = R.drawable.ic_kontak_darurat,
                bgColorHex = "#FEE2E2",
                tintColorHex = "#DC2626",
                actionUrl = "tel:112"
            ),
            UsulanModel(
                judul = "Basarnas / SAR Pekanbaru",
                deskripsi = "Bantuan pencarian dan pertolongan bencana darurat wilayah Riau (Kantor SAR Pekanbaru).",
                tanggal = "TELEPON: 115",
                iconResId = R.drawable.ic_kontak_sar,
                bgColorHex = "#FEF3C7",
                tintColorHex = "#D97706",
                actionUrl = "tel:115"
            ),
            UsulanModel(
                judul = "Dinas Kesehatan Pekanbaru",
                deskripsi = "Informasi layanan kesehatan masyarakat dan perizinan faskes Kota Pekanbaru.",
                tanggal = "WEB: Layanan Dinkes (MPP)",
                iconResId = R.drawable.ic_kontak_kesehatan,
                bgColorHex = "#E6F4F1",
                tintColorHex = "#008080",
                actionUrl = "https://mpp.pekanbaru.go.id/layanan/QmRTN0FCSkNOYjNNM0lpaUUzMkhvQT09/Dinas_Kesehatan"
            ),
            UsulanModel(
                judul = "Dinas Dukcapil Pekanbaru",
                deskripsi = "Portal resmi layanan administrasi kependudukan (KTP-el, KK, Akta, KIA).",
                tanggal = "WEB: disdukcapil.pekanbaru.go.id",
                iconResId = R.drawable.ic_kontak_dukcapil,
                bgColorHex = "#DBEAFE",
                tintColorHex = "#1D4ED8",
                actionUrl = "https://disdukcapil.pekanbaru.go.id/"
            )
        )

        binding.rvUsulan.layoutManager = LinearLayoutManager(requireContext())
        binding.rvUsulan.adapter = UsulanAdapter(listKontakPenting) { item ->
            if (item.actionUrl.startsWith("tel:")) {
                startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(item.actionUrl)))
            } else {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.actionUrl)))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}