package com.jasjus.pmobpert4

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.jasjus.pmobpert4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseBarang
    private lateinit var barangDao: BarangDao
    private lateinit var appExecutor: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseBarang.getDatabase(applicationContext)
        barangDao = db.barangDao()
        appExecutor = AppExecutor()

        // Spinner Status Pernikahan
        val statusOptions = listOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerStatus.adapter = adapter

        // Tombol Simpan
        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val nik = binding.etNik.text.toString()
            val kabupaten = binding.etKabupaten.text.toString()
            val kecamatan = binding.etKecamatan.text.toString()
            val desa = binding.etDesa.text.toString()
            val rt = binding.etRt.text.toString()
            val rw = binding.etRw.text.toString()
            val jk = if (binding.rbLaki.isChecked) "Laki-Laki" else if (binding.rbPerempuan.isChecked) "Perempuan" else ""
            val status = binding.spinnerStatus.selectedItem.toString()

            if (nama.isEmpty() || nik.isEmpty() || jk.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            } else {
                val warga = Barang(0, nama, nik, kabupaten, kecamatan, desa, rt, rw, jk, status)
                appExecutor.diskIO.execute {
                    barangDao.insert(warga)
                }
                Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                clearInput()
            }
        }

        // Tombol Reset
        binding.btnReset.setOnClickListener {
            appExecutor.diskIO.execute {
                barangDao.deleteAll()
            }
            Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
        }

        // Menampilkan daftar data
        barangDao.getAllBarang().observe(this, Observer { list ->
            val dataList = list.mapIndexed { index, w ->
                "${index + 1}. ${w.nama} (${w.jenisKelamin}) - ${w.statusPernikahan}\nNIK: ${w.nik}\nAlamat: RT ${w.rt}/RW ${w.rw}, ${w.desa}, ${w.kecamatan}, ${w.kabupaten}"
            }
            binding.tvDaftar.text =
                if (dataList.isEmpty()) "Belum ada data yang tersimpan." else dataList.joinToString("\n\n")
        })
    }

    private fun clearInput() {
        binding.etNama.text.clear()
        binding.etNik.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRt.text.clear()
        binding.etRw.text.clear()
        binding.rbLaki.isChecked = false
        binding.rbPerempuan.isChecked = false
    }
}
