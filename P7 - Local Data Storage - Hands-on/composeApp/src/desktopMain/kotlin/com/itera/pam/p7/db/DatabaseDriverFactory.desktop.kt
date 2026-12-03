package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Tantangan: simpan di berkas, bukan IN_MEMORY, supaya data bertahan setelah aplikasi ditutup.
        // Tabel hanya dibuat sekali, saat berkas database belum ada.
        val berkas = File(System.getProperty("user.home"), "catatan-p7.db")
        val sudahAda = berkas.exists()
        val driver: SqlDriver = JdbcSqliteDriver("jdbc:sqlite:${berkas.absolutePath}")
        if (!sudahAda) AppDatabase.Schema.create(driver)
        return driver
    }
}