package com.example.tugas2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var pengunjungAdapter: PengunjungAdapter
    private val listPengunjung = ArrayList<Pengunjung>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar: com.google.android.material.appbar.MaterialToolbar = findViewById(R.id.toolbar_main)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Daftar Pengunjung"

        val mainView = findViewById<RecyclerView>(R.id.rv_pengunjung)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.rv_pengunjung)

        tambahDataDummy()

        pengunjungAdapter = PengunjungAdapter(this, listPengunjung)

        recyclerView.adapter = pengunjungAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun tambahDataDummy() {
        val icon = R.drawable.icon

        listPengunjung.add(Pengunjung(icon, "azmiagr", "azmi@gmail.com", "Mahasiswa", "Azmi Al Ghifari", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "irza.dhul", "irza@gmail.com", "Mahasiswa", "Irza Dhulhika", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "alvaro.gaming", "alvaro@gmail.com", "Dosen", "Alvaro", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "didit.deviano", "didit@gmail.com", "Staff", "Radithya Deviano", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "cut.risfa", "cutrrr@gmail.com", "Mahasiswa", "Cut Risfa Zuhra", "Perempuan"))
        listPengunjung.add(Pengunjung(icon, "alfi.tsan", "alfi@gmail.com", "Dosen", "Alfi Tsani", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "jenni.jen", "jenni@gmail.com", "Mahasiswa", "Jennifer Leonardi", "Perempuan"))
        listPengunjung.add(Pengunjung(icon, "hari.setiawan", "hari@gmail.com", "Staff", "Hari Setiawan", "Laki-laki"))
        listPengunjung.add(Pengunjung(icon, "indah.cahyani", "indah@gmail.com", "Mahasiswa", "Indah Cahyani", "Perempuan"))
        listPengunjung.add(Pengunjung(icon, "jaya.wijaya", "jaya@gmail.com", "Dosen", "Jaya Wijaya", "Laki-laki"))
    }
}