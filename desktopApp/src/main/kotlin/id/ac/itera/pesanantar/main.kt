package id.ac.itera.pesanantar

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.ac.itera.pesanantar.ai.buatAsisten
import id.ac.itera.pesanantar.db.DriverFactory
import id.ac.itera.pesanantar.platform.Pemberitahu

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PesanAntarMakanan",
    ) {
        App(
            driverFactory = DriverFactory(),
            apiBaseUrl = System.getenv("PESANAN_API_URL"),
            pemberitahu = object : Pemberitahu {
                override fun tampilkan(judul: String, isi: String) {}
            },
            asisten = buatAsisten(System.getenv("GEMINI_API_KEY") ?: "")
        )
    }
}
