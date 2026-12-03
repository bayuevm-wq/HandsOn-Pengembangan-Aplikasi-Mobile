package com.itera.pam.p10

// Kunci TIDAK ditulis di kode. Diambil per platform:
// Android → BuildConfig (dari local.properties), desktop → variabel lingkungan, iOS → kosong.
expect fun bacaKunciGemini(): String

val GEMINI_API_KEY: String get() = bacaKunciGemini()

// Cocokkan dengan daftar model di dokumentasi Gemini / dropdown AI Studio
const val GEMINI_MODEL = "gemini-flash-latest"
const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"