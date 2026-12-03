package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import io.ktor.client.plugins.HttpTimeout

// Hands-on 1: Ktor Client Dasar & GET Request
// Endpoint: https://jsonplaceholder.typicode.com/users

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// Satu HttpClient untuk seluruh latihan. ignoreUnknownKeys wajib, karena
// server mengirim jauh lebih banyak kunci (username, address, phone, ...) daripada RemoteUser.
val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true
}

suspend fun fetchUsers(): List<RemoteUser> =
    client.get("https://jsonplaceholder.typicode.com/users").body()

@Composable
fun Handson1Screen() {
    var hasil by remember { mutableStateOf("Memuat...") }

    LaunchedEffect(Unit) {
        hasil = try {
            val users = fetchUsers()
            println(users)
            "Berhasil mengambil ${users.size} user:\n" +
                    users.joinToString("\n") { "${it.id}. ${it.name} (${it.email})" }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            "Gagal: ${e.message}"
        }
    }

    Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Text(hasil)
    }
}