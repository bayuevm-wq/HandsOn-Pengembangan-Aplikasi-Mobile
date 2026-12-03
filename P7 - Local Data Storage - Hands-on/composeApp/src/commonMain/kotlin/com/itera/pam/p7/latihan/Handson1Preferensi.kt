package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Hands-on 1: Preferensi sederhana (key-value) di tabel Preferensi SQLDelight.
// Pola read-modify-write: baca nilai lama, hitung yang baru, tulis lagi.

private const val KEY_JUMLAH_DIBUKA = "jumlah_dibuka"

@Composable
fun Handson1Screen(database: AppDatabase) {
    var jumlah by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        val q = database.preferensiQueries
        val lama = q.selectByKey(KEY_JUMLAH_DIBUKA).executeAsOneOrNull()?.toLongOrNull() ?: 0L
        val baru = lama + 1
        q.upsert(KEY_JUMLAH_DIBUKA, baru.toString())
        jumlah = baru
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Preferensi Sederhana")
        Text("Aplikasi ini sudah dibuka: $jumlah kali")
    }
}