package id.ac.itera.pesanantar.ai

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "pesanan" to Skema("STRING"),
        "lokasiAntar" to Skema("STRING", enum = LOKASI_ANTAR),
        "catatanKhusus" to Skema("STRING"),
        "alasan" to Skema("STRING")
    ),
    required = listOf("pesanan", "lokasiAntar", "catatanKhusus")
)