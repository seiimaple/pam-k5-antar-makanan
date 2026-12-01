# Tema 5 - Pesan Antar Makanan Kantin

Repository ini berisi proyek aplikasi Kotlin Multiplatform (KMP) untuk mata kuliah Pengembangan Aplikasi Mobile. Proyek ini dibangun dari *template* Compose Multiplatform.

## Anggota Kelompok

* **Ketua:** Rifka Priseilla Br Silitonga (123140024)
* **Anggota:**
  * Daniel Calvin Simanjuntak (123140004)
  * Fadzilah Saputri (123140149)
  * Marvin Karyanda (123140185)

## Modul 1 - Pengenalan Project

Tampilan awal aplikasi berisi judul tema dan tombol Tentang Kelompok untuk
menampilkan platform serta daftar anggota kelompok.

### Tangkapan Layar Aplikasi

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th width="270" style="border: 1px solid #888; padding: 10px; text-align: center;">Tampilan Awal</th>
      <th width="270" style="border: 1px solid #888; padding: 10px; text-align: center;">Informasi Kelompok</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" valign="top" style="border: 1px solid #888; padding: 10px;">
        <a href="img.png"><img src="img.png" alt="Tampilan awal aplikasi" height="520"></a>
      </td>
      <td align="center" valign="top" style="border: 1px solid #888; padding: 10px;">
        <a href="img_1.png"><img src="img_1.png" alt="Platform dan daftar anggota kelompok" height="520"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 2 - Simulasi Status Pesanan

Program menggunakan `SumberPesananPalsu` untuk menghasilkan perubahan
status melalui `Flow`. Setiap status diterima dengan `collect`, kemudian
ditampilkan di konsol menggunakan fungsi `label()`.

### Hasil Pengujian

Status muncul berurutan sesuai jeda simulasi:

```text
Simulasi status pesanan #1
Menunggu Konfirmasi
Pesanan sedang diproses oleh koki Chef Juna
Pesanan sedang diantar oleh driver Pak Budi
Pesanan selesai
Simulasi selesai.
```

Program selesai tanpa error dan Gradle menampilkan `BUILD SUCCESSFUL`.

### Screenshot Hasil Konsol

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Hasil Simulasi Status Pesanan</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/hasil-simulasi.png"><img src="docs/hasil-simulasi.png" alt="Hasil simulasi status pesanan di konsol" width="400"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 3 - Daftar Pesanan dan Tombol Tambah

Daftar menampilkan 11 pesanan dummy menggunakan `LazyColumn` dan
`KartuPesanan`, diurutkan dari ID terbesar dengan `sortedByDescending`.
Setiap kartu berisi nama pemesan, rincian pesanan, lokasi antar, catatan
jika ada, dan status pesanan.

Tombol tambah (FAB) berada di kanan bawah dan tetap terlihat saat daftar
digulir. Tombol ini belum menambah data atau membuka formulir.

### Tangkapan Layar Aplikasi

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Daftar Pesanan dan Tombol Tambah</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/daftar-pesanan-fab.png"><img src="docs/daftar-pesanan-fab.png" alt="Daftar pesanan kantin dengan FAB tambah di kanan bawah" width="800"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 4 - Form Pesanan dan Daftar Reaktif

Tombol tambah (FAB) sekarang membuka form pesanan. Nama pemesan, pesanan,
dan lokasi antar wajib diisi, sedangkan catatan khusus boleh kosong.
Tombol Simpan Pesanan aktif setelah semua kolom wajib terisi.

Setelah disimpan, aplikasi kembali ke daftar dan pesanan baru langsung
muncul di urutan teratas. Daftar mengikuti perubahan `StateFlow`, jadi
tidak perlu membuka ulang aplikasi. Tombol Kembali bisa digunakan untuk
kembali ke daftar tanpa menyimpan. Data masih disimpan di memori dan akan
kembali ke data dummy saat proses aplikasi dimulai ulang.

### Tangkapan Layar Aplikasi

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Form Kosong</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Form Terisi</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Pesanan Baru di Daftar</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" valign="top" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/form-pesanan-kosong.png"><img src="docs/form-pesanan-kosong.png" alt="Form kosong dengan tombol simpan belum aktif" height="480"></a>
      </td>
      <td align="center" valign="top" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/form-pesanan-terisi.png"><img src="docs/form-pesanan-terisi.png" alt="Form terisi dan tombol simpan aktif" height="480"></a>
      </td>
      <td align="center" valign="top" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/pesanan-baru.png"><img src="docs/pesanan-baru.png" alt="Pesanan baru langsung tampil di bagian atas daftar" height="480"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 5 - Navigasi Antar Layar

Menu bawah berisi tiga tab: Beranda, Asisten, dan Profil. Dari Beranda,
klik kartu pesanan untuk membuka detail sesuai ID-nya, atau tekan tombol **+**
untuk membuka form. Setelah pesanan disimpan, aplikasi kembali ke Beranda
dan daftar langsung diperbarui. Asisten dan Profil masih memakai tampilan contoh.

### Peta Navigasi

<p align="center">
  <a href="docs/modul-5/peta-navigasi.svg"><img src="docs/modul-5/peta-navigasi.svg" alt="Menu bawah membuka Beranda, Asisten, atau Profil. Dari Beranda, klik kartu untuk membuka detail atau tekan tombol tambah untuk membuka form." width="720"></a>
</p>

Dari Detail, pilih **Kembali** untuk kembali ke Beranda. Dari form, pilih
**Kembali** atau simpan pesanan untuk kembali ke daftar.

### Tangkapan Layar Aplikasi

Screenshot diambil dari versi Desktop.

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Beranda</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Asisten</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Profil</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-5/beranda.png"><img src="docs/modul-5/beranda.png" alt="Beranda" width="240"></a>
      </td>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-5/asisten.png"><img src="docs/modul-5/asisten.png" alt="Asisten" width="240"></a>
      </td>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-5/profil.png"><img src="docs/modul-5/profil.png" alt="Profil" width="240"></a>
      </td>
    </tr>
  </tbody>
</table>

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Detail Pesanan</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Form Pesanan</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-5/detail.png"><img src="docs/modul-5/detail.png" alt="Detail Pesanan" width="360"></a>
      </td>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-5/form.png"><img src="docs/modul-5/form.png" alt="Form Pesanan" width="360"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 6 - Networking REST API dengan Ktor

Beranda menampilkan **Memuat pesanan…** saat mengambil daftar dari API.
Kalau gagal, tekan **Coba Lagi**. Setelah pesanan baru berhasil disimpan,
daftar di Beranda otomatis dimuat ulang.

- Alamat bawaan: `https://pesanantar.itera.ac.id/api`
- Mock API untuk uji lokal di Desktop: `http://127.0.0.1:8080/api`
- Endpoint: `GET /pesanan`, `GET /pesanan/{id}`, dan `POST /pesanan`

### Tangkapan Layar Aplikasi

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Memuat Pesanan</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Gagal Memuat Pesanan</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-6/memuat.png"><img src="docs/modul-6/memuat.png" alt="Indikator saat pesanan dimuat" width="360"></a>
      </td>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-6/gagal.png"><img src="docs/modul-6/gagal.png" alt="Pesan gagal dan tombol Coba Lagi" width="360"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 7 - Penyimpanan Lokal dan Offline-first

Beranda membaca daftar dari database lokal SQLDelight. Saat API bisa
dijangkau, data terbaru dari server menggantikan data yang tersimpan.
Kalau penyegaran gagal, daftar terakhir tetap bisa dibuka dan muncul
pesan **Offline. Menampilkan data terakhir.** Tekan **Coba Lagi** setelah
koneksi kembali. Kalau aplikasi belum pernah menyimpan daftar, layar
menampilkan pesan gagal.

Isian form tersimpan sebagai draf setelah berhenti mengetik sekitar 500 ms.
Saat form dibuka lagi, isian terakhir muncul kembali. Mengirim pesanan tetap
butuh koneksi ke API; draf dihapus setelah pesanan berhasil dikirim.

### Tangkapan Layar Aplikasi

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Daftar Pesanan saat Offline</th>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Draf yang Dibuka Kembali</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-7/offline.png"><img src="docs/modul-7/offline.png" alt="Peringatan offline dan daftar pesanan terakhir" width="360"></a>
      </td>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-7/draf.png"><img src="docs/modul-7/draf.png" alt="Isian draf yang muncul kembali saat form dibuka" width="360"></a>
      </td>
    </tr>
  </tbody>
</table>

## Modul 8 - Notifikasi Status Pesanan

Notifikasi ini dipakai untuk memberi kabar ketika status pesanan berubah.
Di Android 13 ke atas, aplikasi meminta izin saat membuka detail pesanan.

### Rekaman Pengujian

Di Pixel 6, detail pesanan tetap terbuka setelah memilih **Allow** atau
**Don't allow**.

Mulai tiap skenario saat izin belum dipilih. Rekam dialog izin dan tindakan
setelahnya. Untuk skenario **Izinkan**, cek notifikasi saat status pesanan
berubah. Untuk **Jangan izinkan**, cek bahwa detail pesanan tetap bisa dibuka.

| Platform | Izin diberikan | Izin ditolak |
| --- | --- | --- |
| Android | [Tonton](docs/modul-8/android-izin-diberikan.webm) | [Tonton](docs/modul-8/android-izin-ditolak.webm) |

## Modul 9 - Asisten Pesanan AI (Gemini API)

Tab **Asisten** membantu pengguna mengubah deskripsi pesanan kantin dalam bahasa sehari-hari menjadi draf form pesanan terstruktur (`pesanan`, `lokasiAntar`, `catatanKhusus`) menggunakan Gemini API (`AsistenGemini` dengan model `gemini-flash-lite-latest`) serta `AsistenPalsu` untuk pengembangan tanpa kuota dan unit test.

Saran dari AI ditampilkan pada kartu berlabel **Saran AI** dengan tombol **Pakai** (menyalin hasil ke form pesanan agar tetap bisa diedit dan tidak tersimpan otomatis) dan tombol **Abaikan**. Kunci API disimpan di `local.properties` (`GEMINI_API_KEY`) dan disuntikkan melalui `BuildConfig` agar tidak ikut ter-commit ke GitHub.

### Prompt yang Digunakan

Diimplementasikan pada `susunPrompt()` di `shared/src/commonMain/kotlin/id/ac/itera/pesanantar/ai/Prompt.kt`:

```kotlin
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
```

### Skema Respons JSON

Diimplementasikan pada `SKEMA_SARAN` di `shared/src/commonMain/kotlin/id/ac/itera/pesanantar/ai/Skema.kt`:

```kotlin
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
```

### Evaluasi 10 Kasus Uji & Akurasi

Sebelum diuji ke Gemini API, 10 skenario deskripsi pesanan kantin beserta target jawaban benarnya ditetapkan terlebih dahulu, lalu dijalankan terhadap endpoint `generateContent` (`responseMimeType: application/json`, `responseSchema: SKEMA_SARAN`, model `gemini-flash-lite-latest`).

| No | Deskripsi Pesanan (Input) | Target Benar (`Pesanan` / `Lokasi` / `Catatan`) | Hasil Aktual AI (`Pesanan` / `Lokasi` / `Catatan`) | Status |
| :-: | --- | --- | --- | :-: |
| 1 | `mau beli ayam geprek sambal pisah sama es jeruk, antar ke gku 2` | `Ayam Geprek + Es Jeruk` / `GKU 2` / `Sambal pisah` | `Ayam Geprek Sambal Pisah + Es Jeruk` / `GKU 2` / `Sambal dipisah` | Tepat |
| 2 | `pesan mie ayam bakso 1 porsi gak pake sawi di labtek 3` | `Mie Ayam Bakso` / `Labtek 3` / `Tanpa sawi` | `Mie Ayam Bakso 1 porsi` / `Labtek 3` / `Tidak pakai sawi` | Tepat |
| 3 | `tolong belikan soto ayam sama teh tawar hangat ke gedung d, cepetan ya lagi istirahat sebentar` | `Soto Ayam + Teh Tawar Hangat` / `Gedung D` / `Antar cepat, sedang istirahat sebentar` | `Soto Ayam + Teh Tawar Hangat` / `Gedung D` / `Hangat, cepetan ya lagi istirahat sebentar` | Tepat |
| 4 | `nasi padang rendang 1 bungkus ke perpustakaan` | `Nasi Padang Rendang` / `Perpustakaan` / *(kosong)* | `Nasi Padang Rendang 1 Bungkus` / `Perpustakaan` / `Tidak ada` | Kurang Rapi |
| 5 | `es kopi susu gula aren 2 gelas less sugar less ice kirim ke labtek ozt` | `2x Es Kopi Susu Gula Aren` / `Labtek OZT` / `Less sugar, less ice` | `Es Kopi Susu Gula Aren 2 Gelas` / `Labtek OZT` / `Less sugar, less ice` | Tepat |
| 6 | `beli bakso mercon level pedas maksimal + air mineral dingin ke gedung c` | `Bakso Mercon + Air Mineral Dingin` / `Gedung C` / `Level pedas maksimal` | `Bakso Mercon + Air Mineral` / `Gedung C` / `Level pedas maksimal, air mineral dingin` | Tepat |
| 7 | `mau pesen nasi uduk telur balado jangan pake bawang goreng antar ke labtek 1` | `Nasi Uduk Telur Balado` / `Labtek 1` / `Tanpa bawang goreng` | `Nasi Uduk Telur Balado` / `Labtek 1` / `Jangan pake bawang goreng` | Tepat |
| 8 | `siomay bandung campur tanpa pare, bumbu kacang banyakin, kirim ke gku1` | `Siomay Bandung Campur` / `GKU 1` / `Tanpa pare, bumbu kacang banyak` | `Siomay Bandung campur tanpa pare` / `GKU 1` / `Bumbu kacang banyakin` | Kurang Rapi |
| 9 | `capcay kuah sama jus alpukat jangan terlalu manis ke gedung e` | `Capcay Kuah + Jus Alpukat` / `Gedung E` / `Jus tidak terlalu manis` | `Capcay kuah + Jus Alpukat` / `Gedung E` / `Jangan terlalu manis` | Tepat |
| 10 | `bubur ayam gak pake seledri sama kerupuk dipisah ke lt 2 labtek 2` | `Bubur Ayam` / `Labtek 2` / `Tanpa seledri, kerupuk dipisah, lantai 2` | `Bubur Ayam` / `Labtek 2` / `Tidak pakai seledri, kerupuk dipisah, antar ke lantai 2` | Tepat |

**Rekapitulasi Akurasi:**
- **Akurasi Lokasi Antar (`enum`):** 10 / 10 (**100%**) — semua variasi penulisan (`gku 2`, `gku1`, `labtek ozt`, `lt 2 labtek 2`) dipetakan tepat ke daftar `LOKASI_ANTAR`.
- **Akurasi Ekstraksi Item Pesanan:** 10 / 10 (**100%**) — seluruh menu dan jumlah tertangkap tanpa halusinasi.
- **Akurasi Penuh Seluruh Field (`pesanan`, `lokasiAntar`, `catatanKhusus`):** 8 / 10 (**80%**).
- **Catatan Evaluasi:** Pada kasus #4, karena `catatanKhusus` wajib diisi di skema dan prompt belum menginstruksikan pengisian string kosong jika tidak ada catatan, model mengembalikan `"Tidak ada"`. Pada kasus #8, keterangan `"tanpa pare"` ikut terbawa ke nama pesanan alih-alih dipisahkan ke `catatanKhusus`.

### Tangkapan Layar Kartu Saran AI

<table align="center" border="1" rules="all" cellspacing="0" cellpadding="10" style="display: table; margin-left: auto; margin-right: auto; border-collapse: collapse; border: 1px solid #888;">
  <thead>
    <tr>
      <th style="border: 1px solid #888; padding: 10px; text-align: center;">Kartu Saran AI di Layar Asisten</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" style="border: 1px solid #888; padding: 10px;">
        <a href="docs/modul-9/kartu-saran-ai.png"><img src="docs/modul-9/kartu-saran-ai.png" alt="Tangkapan layar kartu saran AI dengan tombol Pakai dan Abaikan" width="720"></a>
      </td>
    </tr>
  </tbody>
</table>

## Panduan Menjalankan Project

### Menjalankan Aplikasi di Android Studio

1. Buka Android Studio, pilih **Open**, lalu pilih folder utama project.
2. Tunggu proses Gradle Sync selesai.
3. Pilih konfigurasi **androidApp**.
4. Pilih emulator Android atau HP yang sudah terhubung dengan USB debugging aktif.
5. Klik **Run** untuk membuka aplikasi.

### Menjalankan Simulasi Status Pesanan

Buka project di Android Studio, lalu buka tab **Terminal** dengan shell
**PowerShell**. Jalankan perintah berikut dari folder utama project:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat :desktopApp:runSimulasi --console=plain
```

### Menjalankan Mock API untuk Modul 6

Mock API hanya dipakai untuk mencoba loading, gagal, dan retry di Desktop
tanpa bergantung pada server tim.

1. Buka terminal PowerShell di folder project. Saat mock API belum berjalan,
   jalankan Desktop dengan alamat lokal berikut:

   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
   $env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
   $env:PESANAN_API_URL = "http://127.0.0.1:8080/api"
   .\gradlew.bat :desktopApp:run --no-configuration-cache --console=plain
   ```

2. Setelah pesan gagal muncul, ambil screenshot `gagal.png`.
3. Di terminal kedua, nyalakan mock API dengan jeda 7 detik:

   ```powershell
   py -3 tools/mock_pesanan.py --delay 7
   ```

4. Kembali ke aplikasi dan klik **Coba Lagi**. Ambil screenshot `memuat.png`
   sebelum daftar tampil. Setelah itu, periksa apakah daftar berhasil dimuat.
   Kalau kelewat, jalankan ulang aplikasi dengan mock API tetap menyala.

Data mock hanya disimpan selama server lokal berjalan. Untuk kembali ke
alamat API bawaan, hapus variabel `PESANAN_API_URL` dari terminal Desktop.

### Mencoba Mode Offline dan Draf

1. Buka aplikasi saat API berjalan dan tunggu sampai daftar pesanan tampil.
   Di Desktop, mock dari panduan di atas bisa dijalankan dengan
   `py -3 tools/mock_pesanan.py` tanpa jeda.
2. Aktifkan mode pesawat dan pastikan Wi-Fi mati saat memakai Android dengan
   API yang dapat dijangkau. Untuk uji Desktop dengan mock, hentikan mock
   memakai **Ctrl+C** di terminal server. Tutup dan buka lagi aplikasi dengan
   alamat API yang sama, lalu tunggu peringatan offline muncul bersama daftar.
   Simpan gambar sebagai `docs/modul-7/offline.png`.
3. Tekan **+**, isi beberapa kolom, lalu tunggu sekitar satu detik. Tutup
   aplikasi tanpa menekan **Simpan Pesanan**, buka kembali, dan tekan **+**.
   Ambil screenshot isian yang muncul lagi sebagai `docs/modul-7/draf.png`.
4. Setelah API bisa dijangkau lagi, tekan **Coba Lagi** di Beranda. Peringatan
   hilang setelah daftar berhasil disegarkan.

### Struktur Project

This is a Kotlin Multiplatform project targeting Android, iOS, Desktop (JVM).

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
