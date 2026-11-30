package com.example.catatankuliah.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CatatanRepository {
    private val data = mutableListOf<Catatan>()
    private var idBerikutnya = 1

    private val _catatan = MutableStateFlow<List<Catatan>>(emptyList())
    val catatan: StateFlow<List<Catatan>> = _catatan.asStateFlow()

    suspend fun muatAwal() {
        delay(600)
        _catatan.value = data.toList()
    }

    suspend fun tambah(judul: String, isi: String) {
        delay(300)
        data.add(Catatan(id = idBerikutnya++, judul = judul, isi = isi))
        _catatan.value = data.toList()
    }

    suspend fun hapus(id: Int) {
        delay(200)
        data.removeAll { it.id == id }
        _catatan.value = data.toList()
    }
}