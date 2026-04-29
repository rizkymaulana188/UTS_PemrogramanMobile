package com.example.uts_pemrogramanmobile_seminar

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        tvResult = findViewById(R.id.tvResult)
        btnBack = findViewById(R.id.btnBack)

        val nama = intent.getStringExtra("nama")
        val email = intent.getStringExtra("email")
        val phone = intent.getStringExtra("phone")
        val gender = intent.getStringExtra("gender")
        val seminar = intent.getStringExtra("seminar")

        tvResult.text = """
Nama: $nama
Email: $email
Nomor HP: $phone
Jenis Kelamin: $gender
Seminar: $seminar

Pendaftaran Berhasil
        """.trimIndent()
        val username = intent.getStringExtra("username") ?: "User"

        btnBack.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("username", username)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}
