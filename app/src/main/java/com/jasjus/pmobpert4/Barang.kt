package com.jasjus.pmobpert4

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "barang")
data class Barang(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    @ColumnInfo(name = "nama")
    var nama: String? = null,

    @ColumnInfo(name = "nik")
    var nik: String? = null,

    @ColumnInfo(name = "kabupaten")
    var kabupaten: String? = null,

    @ColumnInfo(name = "kecamatan")
    var kecamatan: String? = null,

    @ColumnInfo(name = "desa")
    var desa: String? = null,

    @ColumnInfo(name = "rt")
    var rt: String? = null,

    @ColumnInfo(name = "rw")
    var rw: String? = null,

    @ColumnInfo(name = "jenis_kelamin")
    var jenisKelamin: String? = null,

    @ColumnInfo(name = "status_pernikahan")
    var statusPernikahan: String? = null
)
