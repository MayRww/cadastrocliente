package com.example.cadastrocliente.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.cadastrocliente.model.Cliente
import kotlinx.coroutines.flow.Flow

@Dao
interface ClienteDao {
    @Query("SELECT * FROM clientes")
    fun getAll(): Flow<List<Cliente>>

    @Insert
    suspend fun insert(cliente: Cliente)
}
