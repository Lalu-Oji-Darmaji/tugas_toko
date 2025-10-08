package com.example.yourapp

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class TestimoniActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_testimoni)

        val btnKembali: Button = findViewById(R.id.buttonKembali)

        // Tombol kembali ke halaman sebelumnya
        btnKembali.setOnClickListener {
            finish() // Menutup activity ini dan kembali ke MainActivity
        }
    }
}