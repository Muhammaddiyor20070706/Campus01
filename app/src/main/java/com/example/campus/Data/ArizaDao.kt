package com.example.campus.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ArizaDao {
    @Query("SELECT * FROM arizalar")
    fun getAllArizalar(): Flow<List<ArizaModel>>

    @Query("SELECT * FROM arizalar WHERE userLogin = :userLogin")
    fun getArizalarByUser(userLogin: String): Flow<List<ArizaModel>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAriza(ariza: ArizaModel)

    @Update
    suspend fun updateAriza(ariza: ArizaModel)

    @Delete
    suspend fun deleteAriza(ariza: ArizaModel)
}
