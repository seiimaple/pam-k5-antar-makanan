package id.ac.itera.pesanantar.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranPesanan(
    val pesanan: String,
    val lokasiAntar: String,
    val catatanKhusus: String = "",
    val alasan: String = ""
)