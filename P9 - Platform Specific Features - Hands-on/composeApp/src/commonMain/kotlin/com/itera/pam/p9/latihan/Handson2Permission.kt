package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (platform-aware)
// Android memeriksa izin sungguhan, iOS/desktop mengembalikan true (stub).

@Composable
fun Handson2Screen() {
    val izinKamera = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (izinKamera) "Diizinkan" else "Belum diizinkan"}")
        Text(
            if (izinKamera) "Kamera siap dipakai untuk foto bukti."
            else "Izin kamera belum diberikan. Foto bersifat opsional, aktifkan lewat Pengaturan bila perlu."
        )
        Button(onClick = { /* simulasi tombol minta izin, di luar cakupan hands-on ini */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}