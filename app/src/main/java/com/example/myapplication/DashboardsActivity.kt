package com.example.myapplication

// Import yang dibutuhin
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class DashboardsActivity : AppCompatActivity() {

    // Simulasi database sementara
    companion object {
        val listDataBarang = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboards)

        // Asumsi lo punya EditText ID: etInputBarang dan Button ID: btnSimpan di XML Dashboard
        val etInput = findViewById<EditText>(R.id.etInputBarang)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnKeHalaman3 = findViewById<Button>(R.id.btnKeDetail)

        btnSimpan.setOnClickListener {
            val namaBarang = etInput.text.toString()
            if (namaBarang.isNotEmpty()) {
                listDataBarang.add(namaBarang) // Fitur CREATE
                etInput.text.clear()
            }
        }

        btnKeHalaman3.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent) // Pindah ke Halaman 3 (READ)
        }
    }
}