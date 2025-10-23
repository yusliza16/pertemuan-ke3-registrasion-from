package com.example.post3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etUmur = findViewById<EditText>(R.id.etUmur)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val nama = etNama.text.toString()
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val umur = etUmur.text.toString()
            val selectedGenderId = rgGender.checkedRadioButtonId
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            // 🔹 Validasi input kosong
            if (nama.isEmpty() || username.isEmpty() || email.isEmpty() ||
                umur.isEmpty() || selectedGenderId == -1 ||
                password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔹 Validasi password sama
            if (password != confirmPassword) {
                Toast.makeText(this, "Password dan Konfirmasi tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔹 Ambil gender
            val gender = findViewById<RadioButton>(selectedGenderId).text.toString()

            // 🔹 Tampilkan notifikasi berhasil
            Toast.makeText(this, "Data berhasil dikirim!", Toast.LENGTH_LONG).show()

            // 🔹 Kirim ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("username", username)
            intent.putExtra("email", email)
            intent.putExtra("umur", umur)
            intent.putExtra("gender", gender)
            intent.putExtra("password", password)
            startActivity(intent)
        }
    }
}
