package id.ac.itera.pesanantar.ai

interface AsistenPesanan {
    suspend fun sarankan(deskripsi: String): Result<SaranPesanan>
}

class AsistenPalsu(
    private val hasil: Result<SaranPesanan> = Result.success(
        SaranPesanan(
            pesanan = "Nasi Goreng + Es Teh",
            lokasiAntar = "GKU 1",
            catatanKhusus = "Pedas, antar cepat",
            alasan = "Saran contoh dari asisten palsu"
        )
    )
) : AsistenPesanan {
    override suspend fun sarankan(deskripsi: String): Result<SaranPesanan> = hasil
}

fun buatAsisten(apiKey: String): AsistenPesanan =
    if (apiKey.isBlank()) AsistenPalsu() else AsistenGemini(apiKey)
