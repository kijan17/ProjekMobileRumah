package com.example.dzaki_3tia

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dzaki_3tia.databinding.FragmentCariBinding

class CariFragment : Fragment() {
    private var _binding: FragmentCariBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: FacilityAdapter

    private var selectedKategori: String = "Semua"
    private var currentQuery: String = ""

    // Data Master 10 Fasilitas Publik Asli Kota Pekanbaru (4 Kategori Terverifikasi)
    private val allData = listOf(
        FacilityModel(
            "RSUD Arifin Achmad Provinsi Riau", "Kesehatan",
            "Jl. Diponegoro No. 2, Sumahilang, Pekanbaru Kota, Pekanbaru 28156",
            "https://smarttourism.pekanbaru.go.id/storage/destinations/17733-rsud-arifin-achmad.jpg",
            "076121618", "https://sirs.kemkes.go.id/fo/home/profile_rs/1471011",
            "RSUD Arifin Achmad Provinsi Riau Pekanbaru"
        ),
        FacilityModel(
            "RS Awal Bros Sudirman Pekanbaru", "Kesehatan",
            "Jl. Jend. Sudirman No. 117, Tengkerang Selatan, Bukit Raya, Pekanbaru 28282",
            "https://awalbros.com/storage/static/logo-our-hospital/rs-awal-bros-pekanbaru.jpeg",
            "1500088", "https://awalbros.com/our-hospitals/rs-awal-bros-pekanbaru",
            "RS Awal Bros Sudirman Pekanbaru"
        ),
        FacilityModel(
            "Eka Hospital Pekanbaru", "Kesehatan",
            "Jl. Ir. Soekarno-Hatta KM 6.5, Tangkerang Barat, Marpoyan Damai, Pekanbaru 28282",
            "https://medicastore.com/images/faskes/RUMAH-SAKIT-EKA-PEKANBARU-MEDICASTORE.jpg",
            "07616989999", "https://www.ekahospital.com/hospital/eka-hospital-pekanbaru",
            "Eka Hospital Pekanbaru"
        ),
        FacilityModel(
            "Polresta Pekanbaru", "Keamanan",
            "Jl. Jend. Ahmad Yani No. 11, Sago, Senapelan, Pekanbaru 28151",
            "https://www.polrestapekanbaru.com/foto/gambar/8/wide-foto-kantor-polresta-pekanbaru-k2ykltdusk.jpg",
            "076121110", "https://www.polrestapekanbaru.com/",
            "Polresta Pekanbaru Jl Ahmad Yani"
        ),
        FacilityModel(
            "Dinas Damkar & Penyelamatan Pekanbaru", "Keamanan",
            "Jl. Cempaka No. 31A, Pulau Karomah, Sukajadi, Pekanbaru 28127",
            "https://www.riauonline.co.id/foto/bank/images2/Mobil-Damkar-baru.jpg",
            "076122382", "https://www.pekanbaru.go.id/",
            "Dinas Pemadam Kebakaran dan Penyelamatan Kota Pekanbaru Jl Cempaka"
        ),
        FacilityModel(
            "Mal Pelayanan Publik (MPP) Pekanbaru", "Layanan Publik",
            "Jl. Jend. Sudirman No. 464, Jadirejo, Sukajadi, Pekanbaru 28121",
            "https://mpp.pekanbaru.go.id/assets/images/bg_mpp.jpg",
            "076128262", "https://mpp.pekanbaru.go.id/",
            "Mal Pelayanan Publik Kota Pekanbaru"
        ),
        FacilityModel(
            "Disdukcapil Kota Pekanbaru", "Layanan Publik",
            "Jl. Jend. Sudirman No. 464 (Komplek MPP), Jadirejo, Sukajadi, Pekanbaru 28121",
            "https://www.riaunews.com/wp-content/uploads/2026/05/Kantor-Disdukcapil-Pekanbaru.jpg",
            "082172852183", "https://disdukcapil.pekanbaru.go.id/",
            "Disdukcapil Kota Pekanbaru"
        ),
        FacilityModel(
            "Bandara Internasional SSK II Pekanbaru", "Transportasi/Umum",
            "Jl. Bandara SSK II, Maharatu, Marpoyan Damai, Pekanbaru 28288",
            "https://upload.wikimedia.org/wikipedia/commons/8/84/Sultan_Syarif_Kasim_II_International_Airport_Riau.JPG",
            "0761674694", "https://www.sultansyarifkasim2-airport.com/",
            "Bandara Internasional Sultan Syarif Kasim II Pekanbaru"
        ),
        FacilityModel(
            "Terminal Bandar Raya Payung Sekaki (BRPS)", "Transportasi/Umum",
            "Jl. Tuanku Tambusai, Labuh Baru Barat, Payung Sekaki, Pekanbaru 28292",
            "https://hubdat.kemenhub.go.id/media/original_images/WhatsApp_Image_2022-11-14_at_10.13.38.jpeg",
            "081703180000", "https://hubdat.kemenhub.go.id/id/bptd/riau/satuan-pelayanan/tta-brs/",
            "Terminal Bandar Raya Payung Sekaki Pekanbaru"
        ),
        FacilityModel(
            "Perpustakaan Soeman HS Pekanbaru", "Transportasi/Umum",
            "Jl. Jend. Sudirman No. 462, Jadirejo, Sukajadi, Pekanbaru 28126",
            "https://asset.kompas.com/crops/4gy7gY0ms7ZlIPYkgs1gjq-8Cp4=/160x56:800x483/1200x800/data/photo/2021/09/13/613e32a7d7e0f.jpg",
            "076126613", "https://dipersip.riau.go.id/",
            "Perpustakaan Soeman HS Pekanbaru"
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCariBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FacilityAdapter(
            facilityList = allData,
            onItemClick = { item ->
                val opsi = arrayOf(
                    "Hubungi Telepon (${item.telepon})",
                    "Kunjungi Website Resmi",
                    "Buka Rute di Google Maps"
                )
                AlertDialog.Builder(requireContext())
                    .setTitle(item.nama)
                    .setItems(opsi) { _, which ->
                        when (which) {
                            0 -> startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${item.telepon}")))
                            1 -> startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.webUrl)))
                            2 -> bukaGoogleMaps(item.lokasiMaps)
                        }
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            },
            onMapsClick = { item ->
                bukaGoogleMaps(item.lokasiMaps)
            }
        )

        binding.rvFasilitas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFasilitas.adapter = adapter

        // Pencarian real-time berdasarkan nama, alamat, atau kategori
        binding.etSearchFasilitas.addTextChangedListener { editable ->
            currentQuery = editable?.toString()?.trim().orEmpty()
            applyFilter()
        }

        // Filter ChipGroup (4 kategori + Semua)
        binding.chipGroupKategori.setOnCheckedStateChangeListener { _, checkedIds ->
            selectedKategori = when (checkedIds.firstOrNull()) {
                R.id.chipKesehatan -> "Kesehatan"
                R.id.chipKeamanan -> "Keamanan"
                R.id.chipLayananPublik -> "Layanan Publik"
                R.id.chipTransportasi -> "Transportasi/Umum"
                else -> "Semua"
            }
            applyFilter()
        }
    }

    private fun applyFilter() {
        val filteredList = allData.filter { item ->
            val matchKategori = selectedKategori == "Semua" || item.kategori == selectedKategori
            val matchQuery = currentQuery.isEmpty() ||
                    item.nama.contains(currentQuery, ignoreCase = true) ||
                    item.deskripsi.contains(currentQuery, ignoreCase = true) ||
                    item.kategori.contains(currentQuery, ignoreCase = true)
            matchKategori && matchQuery
        }
        adapter.updateData(filteredList)
        binding.tvEmptyCari.visibility = if (filteredList.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun bukaGoogleMaps(lokasi: String) {
        val query = Uri.encode(lokasi)
        val mapUrl = Uri.parse("https://www.google.com/maps/search/?api=1&query=$query")

        val chromeIntent = Intent(Intent.ACTION_VIEW, mapUrl).apply {
            setPackage("com.android.chrome")
        }

        try {
            startActivity(chromeIntent)
        } catch (e: Exception) {
            startActivity(Intent(Intent.ACTION_VIEW, mapUrl))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}