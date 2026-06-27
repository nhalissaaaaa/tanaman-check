package com.example.myviewmodel

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import com.example.myviewmodel.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)

        // Tampilkan hasil yang tersimpan di ViewModel (tidak hilang saat rotate)
        displayResult()
        displayHasilLingkaran()

        // Tombol Hitung Volume Balok
        activityMainBinding.btnCalculate.setOnClickListener {
            val width = activityMainBinding.edtWidth.text.toString()
            val height = activityMainBinding.edtHeight.text.toString()
            val length = activityMainBinding.edtLength.text.toString()
            when {
                width.isEmpty() -> activityMainBinding.edtWidth.error = "Masih kosong"
                height.isEmpty() -> activityMainBinding.edtHeight.error = "Masih kosong"
                length.isEmpty() -> activityMainBinding.edtLength.error = "Masih kosong"
                else -> {
                    viewModel.calculate(width, height, length)
                    displayResult()
                }
            }
        }

        // Tombol Hitung Lingkaran πr²
        activityMainBinding.btnHitungLingkaran.setOnClickListener {
            val r = activityMainBinding.edtRadius.text.toString()
            when {
                r.isEmpty() -> activityMainBinding.edtRadius.error = "Masih kosong"
                r.toDoubleOrNull() == null || r.toDouble() <= 0 ->
                    activityMainBinding.edtRadius.error = "Masukkan angka yang valid"
                else -> {
                    viewModel.hitungLingkaran(r)
                    displayHasilLingkaran()
                }
            }
        }
    }

    private fun displayResult() {
        activityMainBinding.tvResult.text = viewModel.result.toString()
    }

    private fun displayHasilLingkaran() {
        if (viewModel.luasLingkaran > 0) {
            activityMainBinding.layoutHasilLingkaran.visibility = View.VISIBLE
            activityMainBinding.tvHasilLuas.text =
                String.format("%.4f", viewModel.luasLingkaran)
            activityMainBinding.tvHasilKeliling.text =
                String.format("%.4f", viewModel.kelilingLingkaran)
        }
    }
}
