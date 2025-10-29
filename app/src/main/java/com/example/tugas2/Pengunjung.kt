package com.example.tugas2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Pengunjung(
    val foto: Int,
    val username: String,
    val email: String,
    val jabatan: String,
    val namaLengkap: String,
    val gender: String
) : Parcelable