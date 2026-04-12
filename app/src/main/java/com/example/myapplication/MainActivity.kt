package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()

            if (username.isNotEmpty()) {
                // Pindah ke DashboardsActivity
                val intent = Intent(this, DashboardsActivity::class.java)
                intent.putExtra("USER", username)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Silakan isi username", Toast.LENGTH_SHORT).show()
            }
        }
    }
}