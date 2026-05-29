package com.example.aplikasikontak

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "KontakDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE tabel_kontak (id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, nomor TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS tabel_kontak")
        onCreate(db)
    }

    fun simpanKontak(nama: String, nomor: String): Long {
        val db = this.writableDatabase
        val v = ContentValues()
        v.put("nama", nama)
        v.put("nomor", nomor)
        return db.insert("tabel_kontak", null, v)
    }

    fun bacaSemuaKontak(): ArrayList<String> {
        val daftar = ArrayList<String>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM tabel_kontak", null)

        if (cursor.moveToFirst()) {
            do {
                val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama"))
                val nomor = cursor.getString(cursor.getColumnIndexOrThrow("nomor"))
                daftar.add("$nama\n$nomor")
            } while (cursor.moveToNext())
        }
        cursor.close()
        return daftar
    }
}