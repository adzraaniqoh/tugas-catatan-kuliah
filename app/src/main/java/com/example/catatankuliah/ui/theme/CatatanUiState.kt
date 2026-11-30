package com.example.catatankuliah.ui

import com.example.catatankuliah.data.Catatan

data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val judulInput: String = "",
    val isiInput: String = "",
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)
