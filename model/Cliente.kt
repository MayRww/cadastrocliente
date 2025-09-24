package com.example.cadastrocliente.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // ID será gerado automaticamente pelo Room
    val nome: String,
    val email: String
)
