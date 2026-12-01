package id.ac.itera.pesanantar

import androidx.compose.ui.window.ComposeUIViewController
import id.ac.itera.pesanantar.ai.buatAsisten
import id.ac.itera.pesanantar.db.DriverFactory
import id.ac.itera.pesanantar.platform.PemberitahuIos
import platform.Foundation.NSBundle

fun MainViewController() = ComposeUIViewController {
    val apiKey = NSBundle.mainBundle.objectForInfoDictionaryKey("GEMINI_API_KEY") as? String ?: ""
    App(
        driverFactory = DriverFactory(),
        pemberitahu = PemberitahuIos(),
        asisten = buatAsisten(apiKey)
    )
}