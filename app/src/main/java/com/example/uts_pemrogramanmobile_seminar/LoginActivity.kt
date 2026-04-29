package com.example.uts_pemrogramanmobile_seminar

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inisialisasi View
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        // Menambahkan inisialisasi untuk TextView Register
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        tvRegister.setOnClickListener {

            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // Ambil data kiriman dari Register (jika ada)
        val userReg = intent.getStringExtra("user_reg")
        val passReg = intent.getStringExtra("pass_reg")

        btnLogin.setOnClickListener {
            val usernameInput = etUsername.text.toString()
            val passwordInput = etPassword.text.toString()

            // AMBIL DATA YANG TADI DISIMPAN DARI REGISTER
            val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
            val savedUser = sharedPref.getString("saved_user", "Kiko")
            val savedPass = sharedPref.getString("saved_pass", "kiko123")

            if (usernameInput == savedUser && passwordInput == savedPass) {
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("username", usernameInput)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Username/Password Salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}