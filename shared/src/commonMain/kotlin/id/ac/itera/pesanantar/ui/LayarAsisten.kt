package id.ac.itera.pesanantar.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.pesanantar.ai.SaranPesanan

@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    onPakaiSaran: (SaranPesanan) -> Unit
) {
    val state by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }
    val sedangMemuat = state is AsistenUiState.Memuat

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Asisten Pesanan", style = MaterialTheme.typography.headlineMedium)

        Text(
            text = "Teks deskripsi akan diproses oleh layanan AI. Jangan masukkan data pribadi seperti nama, NIM, atau nomor HP.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsikan pesanan kantinmu") },
            placeholder = { Text("Contoh: Mau nasi goreng pedas dan es teh, antar ke GKU 1") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            enabled = !sedangMemuat
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = !sedangMemuat && deskripsi.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (sedangMemuat) "Meminta saran..." else "Minta saran")
        }

        when (val s = state) {
            AsistenUiState.Kosong -> Unit

            AsistenUiState.Memuat -> {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator()
                }
            }

            is AsistenUiState.Saran -> {
                KartuSaranAi(
                    saran = s.isi,
                    onAbaikan = { vm.abaikan() },
                    onPakai = {
                        onPakaiSaran(s.isi)
                        vm.abaikan()
                    }
                )
            }

            is AsistenUiState.Gagal -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = s.pesan,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        OutlinedButton(onClick = { vm.minta(deskripsi) }) {
                            Text("Coba lagi")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KartuSaranAi(
    saran: SaranPesanan,
    onAbaikan: () -> Unit,
    onPakai: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "Saran AI",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Text("Pesanan", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(saran.pesanan, style = MaterialTheme.typography.bodyLarge)

            Text("Lokasi Antar", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(saran.lokasiAntar, style = MaterialTheme.typography.bodyLarge)

            if (saran.catatanKhusus.isNotBlank()) {
                Text("Catatan Khusus", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(saran.catatanKhusus, style = MaterialTheme.typography.bodyMedium)
            }

            if (saran.alasan.isNotBlank()) {
                Text("Alasan", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(saran.alasan, style = MaterialTheme.typography.bodySmall)
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                OutlinedButton(onClick = onAbaikan) {
                    Text("Abaikan")
                }
                Button(onClick = onPakai) {
                    Text("Pakai")
                }
            }
        }
    }
}