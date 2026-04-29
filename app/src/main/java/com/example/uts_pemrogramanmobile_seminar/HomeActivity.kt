package com.example.uts_pemrogramanmobile_seminar

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvUser: TextView
    private lateinit var btnDaftar: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvUser = findViewById<TextView>(R.id.tvUser)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val username = intent.getStringExtra("username") ?: "User"
        tvUser.text = "Selamat datang, $username"

        btnDaftar.setOnClickListener {
            val intent = Intent(this, SeminarFormActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
        }
    }
}