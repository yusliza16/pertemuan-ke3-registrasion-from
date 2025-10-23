package com.example.post3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val nama = intent.getStringExtra("nama")
        val username = intent.getStringExtra("username")
        val email = intent.getStringExtra("email")
        val umur = intent.getStringExtra("umur")
        val gender = intent.getStringExtra("gender")
        val password = intent.getStringExtra("password")

        // Tampilkan semua hasil inputan
        tvResult.text = """
            Nama Lengkap : $nama
            Username     : $username
            Email        : $email
            Umur         : $umur
            Jenis Kelamin: $gender
            Password     : $password
        """.trimIndent()

        // Tombol kembali ke form
        btnKembali.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
