package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

// Hands-on 2 (Tantangan): Passing Data dengan rute bertipe.
// Rute string "detail/{itemId}" diganti data class, dan argumen dibaca dengan toRoute().
// Salah tipe atau salah nama argumen sekarang ketahuan saat compile, bukan crash saat jalan.

@Serializable
private object RuteDaftarItem

@Serializable
private data class RuteDetailItem(val itemId: Int)

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = RuteDaftarItem) {
        composable<RuteDaftarItem> {
            HomeListScreen(bukaDetail = { id -> navController.navigate(RuteDetailItem(id)) })
        }
        composable<RuteDetailItem> { entry ->
            val rute: RuteDetailItem = entry.toRoute()
            DetailItemScreen(itemId = rute.itemId, kembali = { navController.popBackStack() })
        }
    }
}

// Layar tidak menerima NavController, hanya lambda (event naik)
@Composable
private fun HomeListScreen(bukaDetail: (Int) -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")
        daftarItem.forEach { item ->
            Button(onClick = { bukaDetail(item.id) }) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemScreen(itemId: Int, kembali: () -> Unit) {
    val item = daftarItem.find { it.id == itemId }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")
        Button(onClick = kembali) {
            Text("< Kembali")
        }
    }
}