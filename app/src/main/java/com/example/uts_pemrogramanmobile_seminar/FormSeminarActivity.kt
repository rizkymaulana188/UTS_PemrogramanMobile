package com.example.uts_pemrogramanmobile_seminar

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SeminarFormActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etTanggal: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var spinner: Spinner
    private lateinit var cbAgree: CheckBox
    private lateinit var btnSubmit: Button
    private var username: String? = null

    //Data Seminar
    private val seminarList = arrayOf(
        "Pilih Seminar",
        "Berpikir Digital Ala Milenial. Kuasai Teknologi & Raih Suksesmu di Era Digital",
        "Implementasi Internet of Things(IOT) untuk Meningkatkan Inovasi dan Daya Saing Industri",
        "Penerapan Enterprise Architecture & Big Data Untuk Meningkatkan Keunggulan Bisnis",
        "Pemanfaatan Machine Learning untuk Optimasi Basis Data Skala Besar",
        "Inovasi Teknologi Cloud untuk Startup Masa Depan",
        "Peluang dan Tantangan Blockchain di Era Digital",
        "Digital Entrepreneur & Pentingnya Legalitas Produk",
        "Kesadaran Keamanan Digital di Era Teknologi"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form_seminar)

        username = intent.getStringExtra("username")

        initView()
        setupSpinner()
        setupRealtimeValidation()
        setupSubmit()
    }

    private fun initView() {
        etNama = findViewById(R.id.etNama)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etTanggal = findViewById(R.id.etTanggal)
        rgGender = findViewById(R.id.rgGender)
        spinner = findViewById(R.id.spinnerSeminar)
        cbAgree = findViewById(R.id.cbAgree)
        btnSubmit = findViewById(R.id.btnSubmit)
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, seminarList)
        spinner.adapter = adapter
    }

    //RealtimeValidasi
    private fun setupRealtimeValidation() {
        etEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val email = s.toString()
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etEmail.error = "Email tidak valid"
                } else {
                    etEmail.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        etPhone.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val phone = s.toString()
                if (!phone.matches(Regex("^08[0-9]{8,11}$"))) {
                    etPhone.error = "Nomor HP harus 10-13 digit dan diawali 08"
                } else {
                    etPhone.error = null
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    //Validasi
    private fun validate(): Boolean {
        val nama = etNama.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()

        if (nama.isEmpty()) {
            etNama.error = "Nama wajib diisi"
            return false
        }

        if (email.isEmpty()) {
            etEmail.error = "Email wajib diisi"
            return false
        }

        if (!email.contains("@")) {
            etEmail.error = "Email harus valid"
            return false
        }

        if (phone.isEmpty()) {
            etPhone.error = "Nomor HP wajib diisi"
            return false
        }

        if (!phone.matches(Regex("^08[0-9]{8,11}$"))) {
            etPhone.error = "Nomor HP tidak valid"
            return false
        }


        if (rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Pilih jenis kelamin", Toast.LENGTH_SHORT).show()
            return false
        }

        if (spinner.selectedItemPosition == 0) {
            Toast.makeText(this, "Pilih seminar", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!cbAgree.isChecked) {
            Toast.makeText(this, "Harus menyetujui", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun setupSubmit() {
        btnSubmit.setOnClickListener {
            if (validate()) {

                val nama = etNama.text.toString()
                val email = etEmail.text.toString()
                val phone = etPhone.text.toString()
                val seminar = spinner.selectedItem.toString()
                val tanggal = etTanggal.text.toString()

                val gender = if (rgGender.checkedRadioButtonId == R.id.rbLaki)
                    "Laki-laki" else "Perempuan"

                AlertDialog.Builder(this)
                    .setTitle("Konfirmasi")
                    .setMessage("Apakah data yang Anda isi sudah benar?")
                    .setPositiveButton("Ya") { _, _ ->

                        val intent = Intent(this, ResultActivity::class.java)
                        intent.putExtra("username", username)

                        intent.putExtra("nama", nama)
                        intent.putExtra("email", email)
                        intent.putExtra("phone", phone)
                        intent.putExtra("gender", gender)
                        intent.putExtra("seminar", seminar)
                        intent.putExtra("tanggal", tanggal)

                        startActivity(intent)
                    }
                    .setNegativeButton("Tidak", null)
                    .show()
            }
        }
    }
}