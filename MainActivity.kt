package com.example.cadastrocliente

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.cadastrocliente.data.AppDatabase
import com.example.cadastrocliente.ui.ClienteScreen
import com.example.cadastrocliente.viewmodel.ClienteViewModel
import com.example.cadastrocliente.viewmodel.ClienteViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Pegando o DAO do banco de dados
        val dao = AppDatabase.getDatabase(applicationContext).clienteDao()

        // Criando ViewModel com o DAO
        val viewModel = ViewModelProvider(
            this,
            ClienteViewModelFactory(dao)
        ).get(ClienteViewModel::class.java)

        // Carregando UI
        setContent {
            ClienteScreen(viewModel)
        }
    }
}
