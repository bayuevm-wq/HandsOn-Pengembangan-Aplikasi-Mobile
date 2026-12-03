package com.itera.pam.p10

actual fun bacaKunciGemini(): String = System.getenv("GEMINI_API_KEY") ?: ""