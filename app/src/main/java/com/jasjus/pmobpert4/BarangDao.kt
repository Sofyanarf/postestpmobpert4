package com.jasjus.pmobpert4

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface BarangDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(barang: Barang)

    @Query("DELETE FROM barang")
    fun deleteAll()

    @Query("SELECT * FROM barang ORDER BY id ASC")
    fun getAllBarang(): LiveData<List<Barang>>
}
