package com.example.catatankuliah.ui

sealed interface CatatanEvent {
    data class JudulBerubah(val nilai: String) : CatatanEvent
    data class IsiBerubah(val nilai: String) : CatatanEvent
    data object Simpan : CatatanEvent
    data class Hapus(val id: Int) : CatatanEvent
}