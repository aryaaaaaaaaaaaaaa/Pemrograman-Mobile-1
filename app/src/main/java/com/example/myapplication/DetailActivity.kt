package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Ambil data dari static list di Dashboard
        val data = DashboardsActivity.listDataBarang

        // Skenario: Menampilkan data pertama dan menghapusnya
        // Di sini lo bisa pake TextView buat nampilin, dan Button buat hapus
        val tvStatus = findViewById<TextView>(R.id.tvDisplayData)
        val btnHapus = findViewById<Button>(R.id.btnHapusData)
        // Cari baris ini di bagian bawah onCreate
        val btnBack = findViewById<Button>(R.id.btnBack)



        if (data.isNotEmpty()) {
            tvStatus.text = "Barang: ${data[0]}"
        }
        btnBack.setOnClickListener {
            finish() // Perintah untuk menutup halaman ini dan balik ke halaman sebelumnya
        }
        btnHapus.setOnClickListener {
            if (data.isNotEmpty()) {
                data.removeAt(0) // Fitur DELETE
                tvStatus.text = "Data terhapus!"
            }
        }
    }
}