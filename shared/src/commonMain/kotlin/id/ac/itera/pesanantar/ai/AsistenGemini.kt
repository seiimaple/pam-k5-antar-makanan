package id.ac.itera.pesanantar.ai

import id.ac.itera.pesanantar.data.buatClient
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

class AsistenGemini(
    private val apiKey: String,
    private val client: HttpClient = buatClient(),
    private val baseUrl: String = "https://generativelanguage.googleapis.com/v1beta",
    private val model: String = "gemini-flash-lite-latest"
) : AsistenPesanan {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(deskripsi: String): Result<SaranPesanan> = runCatching {
        val url = "${baseUrl.trimEnd('/')}/models/$model:generateContent?key=$apiKey"
        val request = GeminiRequest(
            contents = listOf(Content(parts = listOf(Part(text = susunPrompt(deskripsi))))),
            generationConfig = GenerationConfig(
                responseMimeType = "application/json",
                responseSchema = SKEMA_SARAN
            )
        )

        val response: GeminiResponse = client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()

        val teks = response.candidates
            ?.firstOrNull()
            ?.content
            ?.parts
            ?.firstOrNull()
            ?.text
            ?: error("Respons kosong")

        json.decodeFromString<SaranPesanan>(teks)
    }
}
