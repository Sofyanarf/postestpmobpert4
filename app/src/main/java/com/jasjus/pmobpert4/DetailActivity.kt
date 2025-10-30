package com.jasjus.pmobpert4

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jasjus.pmobpert4.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra("nama")
        val nik = intent.getStringExtra("nik")
        val kabupaten = intent.getStringExtra("kabupaten")
        val kecamatan = intent.getStringExtra("kecamatan")
        val desa = intent.getStringExtra("desa")
        val rt = intent.getStringExtra("rt")
        val rw = intent.getStringExtra("rw")
        val jk = intent.getStringExtra("jk")
        val status = intent.getStringExtra("status")

        binding.tvDetail.text = """
            Nama: $nama
            NIK: $nik
            Jenis Kelamin: $jk
            Status Pernikahan: $status
            Alamat:
            RT $rt / RW $rw
            $desa, $kecamatan, $kabupaten
        """.trimIndent()
    }
}
