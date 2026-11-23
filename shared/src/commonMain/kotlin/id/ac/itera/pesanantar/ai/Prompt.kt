package id.ac.itera.pesanantar.ai

val LOKASI_ANTAR = listOf(
    "GKU 1",
    "GKU 2",
    "Labtek 1",
    "Labtek 2",
    "Labtek 3",
    "Labtek OZT",
    "Gedung C",
    "Gedung D",
    "Gedung E",
    "Perpustakaan"
)

fun susunPrompt(deskripsi: String) = buildString {
    // 1. Peran
    appendLine("Kamu adalah asisten pemesanan makanan kantin kampus ITERA.")
    // 2. Konteks
    appendLine("Daftar lokasi antar yang tersedia: " + LOKASI_ANTAR.joinToString())
    appendLine("Ekstrak nama pesanan, pilih lokasi antar dari daftar di atas, dan rangkum catatan khusus (seperti tingkat pedas, es, atau keterangan buru-buru) jika ada.")
    // 3. Format
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    // 4. Contoh
    appendLine("Contoh: 'mau pesan nasi goreng pedas sama es teh antar ke GKU 1 cepat mau masuk kelas' berarti")
    appendLine("pesanan: Nasi Goreng + Es Teh, lokasiAntar: GKU 1, catatanKhusus: Pedas, antar cepat.")
    // Deskripsi pemesan di paling akhir
    append("Deskripsi pemesan: $deskripsi")
}