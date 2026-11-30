package com.example.catatankuliah.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.catatankuliah.data.Catatan
import com.example.catatankuliah.ui.theme.CatatanKuliahTheme

@Composable
fun CatatanScreen(viewModel: CatatanViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CatatanContent(state = state, onEvent = viewModel::onEvent)
}

@Composable
fun CatatanContent(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Catatan Kuliah", style = MaterialTheme.typography.headlineSmall)

        Text(
            "Layar membaca state. Tombol hanya mengirim event ke ViewModel.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = state.judulInput,
            onValueChange = { onEvent(CatatanEvent.JudulBerubah(it)) },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = state.isiInput,
            onValueChange = { onEvent(CatatanEvent.IsiBerubah(it)) },
            label = { Text("Isi catatan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        Button(
            onClick = { onEvent(CatatanEvent.Simpan) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }

        state.pesan?.let { pesan ->
            val gagal = pesan.contains("kosong", ignoreCase = true)
            Text(
                text = pesan,
                color = if (gagal) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.primary
                },
                fontWeight = FontWeight.Medium
            )
        }

        DaftarCatatan(state = state, onEvent = onEvent)
    }
}

@Composable
private fun DaftarCatatan(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    when {
        state.sedangMemuat -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        state.daftar.isEmpty() -> {
            Text(
                text = "Belum ada catatan",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        else -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                state.daftar.forEach { catatan ->
                    CatatanItem(catatan = catatan, onEvent = onEvent)
                }
            }
        }
    }
}

@Composable
private fun CatatanItem(
    catatan: Catatan,
    onEvent: (CatatanEvent) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = catatan.judul,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                if (catatan.isi.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(text = catatan.isi, style = MaterialTheme.typography.bodyMedium)
                }
            }
            TextButton(onClick = { onEvent(CatatanEvent.Hapus(catatan.id)) }) {
                Text("Hapus")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CatatanScreenPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                daftar = listOf(Catatan(1, "Contoh", "Isi contoh")),
                sedangMemuat = false
            ),
            onEvent = {}
        )
    }
}