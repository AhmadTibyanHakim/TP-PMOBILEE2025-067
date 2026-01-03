package com.tp_pmobilee2025

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Penginapan(
    val id: String = "",
    val nama: String = "",
    val alamat: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val harga: String = "0",
    val jenis: String = "",
    val fasilitas: List<String> = emptyList(),
    val deskripsi: String = "",
    val fotoDrawable: Int = R.drawable.ic_launcher_background,
    val rating: Float = 0f,
    val kontak: String = ""
) : Parcelable
