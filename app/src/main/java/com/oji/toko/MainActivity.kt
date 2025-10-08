package com.example.yourapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referensi tombol
        val btnTestimoni: Button = findViewById(R.id.buttonTestimoni)
        val btnShare: Button = findViewById(R.id.buttonShare)

        // Tombol Testimoni membuka halaman baru
        btnTestimoni.setOnClickListener {
            val intent = Intent(this, TestimoniActivity::class.java)
            startActivity(intent)
        }

        // Tombol Share membuka menu berbagi teks
        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Bagikan Produk")
            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                "Cek produk keren ini! Rp. 10.000 - Nama Produk"
            )
            startActivity(Intent.createChooser(shareIntent, "Bagikan via"))
        }
    }
}