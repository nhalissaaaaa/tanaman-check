package com.example.myviewmodel

import androidx.lifecycle.ViewModel
import kotlin.math.PI

class MainViewModel : ViewModel() {

    // --- Volume Balok (sesuai codelab) ---
    var result = 0

    fun calculate(width: String, height: String, length: String) {
        result = width.toInt() * height.toInt() * length.toInt()
    }

    // --- Luas Lingkaran πr² (dari papan tulis) ---
    var luasLingkaran = 0.0
    var kelilingLingkaran = 0.0

    fun hitungLingkaran(r: String) {
        val radius = r.toDouble()
        luasLingkaran = PI * radius * radius
        kelilingLingkaran = 2 * PI * radius
    }
}
