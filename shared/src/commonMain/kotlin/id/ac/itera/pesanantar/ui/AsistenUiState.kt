package id.ac.itera.pesanantar.ui

import id.ac.itera.pesanantar.ai.SaranPesanan

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranPesanan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}