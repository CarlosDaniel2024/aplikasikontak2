package com.example.aplikasikontak

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = DatabaseHelper(this)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNomor = findViewById<EditText>(R.id.etNomor)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val lvKontak = findViewById<ListView>(R.id.lvKontak)

        // Fungsi untuk memperbarui tampilan list
        fun refreshList() {
            val data = db.bacaSemuaKontak()
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, data)
            lvKontak.adapter = adapter
        }

        // Jalankan refresh saat aplikasi pertama dibuka
        refreshList()

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nomor = etNomor.text.toString()

            // VALIDASI: jika input kosong
            if (nama.isEmpty() || nomor.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
            } else {
                val hasil = db.simpanKontak(nama, nomor)
                if (hasil != -1L) {
                    Toast.makeText(this, "Berhasil simpan", Toast.LENGTH_SHORT).show()
                    etNama.text.clear()
                    etNomor.text.clear()
                    refreshList() // Perbarui list setelah simpan
                }
            }
        }
    }
}