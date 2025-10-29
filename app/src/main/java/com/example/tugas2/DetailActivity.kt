package com.example.tugas2

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)



        val toolbar: com.google.android.material.appbar.MaterialToolbar = findViewById(R.id.toolbar_detail)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Detail Pengunjung"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        val data = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("DATA_PENGUNJUNG", Pengunjung::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("DATA_PENGUNJUNG")
        }

        val foto: ImageView = findViewById(R.id.detail_iv_foto)
        val nama: TextView = findViewById(R.id.detail_tv_nama)
        val username: TextView = findViewById(R.id.detail_tv_username)
        val email: TextView = findViewById(R.id.detail_tv_email)
        val jabatan: TextView = findViewById(R.id.detail_tv_jabatan)
        val gender: TextView = findViewById(R.id.detail_tv_gender)

        if (data != null) {
            foto.setImageResource(data.foto)
            nama.text = data.namaLengkap
            username.text = "Username: ${data.username}"
            email.text = "Email: ${data.email}"
            jabatan.text = "Jabatan: ${data.jabatan}"
            gender.text = "Gender: ${data.gender}"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}