package com.example.cadastrocliente.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.cadastrocliente.data.ClienteDao
import com.example.cadastrocliente.model.Cliente
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ClienteViewModel(private val dao: ClienteDao) : ViewModel() {

    private val _clientes = MutableStateFlow<List<Cliente>>(emptyList())
    val clientes: StateFlow<List<Cliente>> = _clientes

    init {
        viewModelScope.launch {
            dao.getAll().collect {
                _clientes.value = it
            }
        }
    }

    fun addCliente(nome: String, email: String) {
        if (_clientes.value.size >= 20) return

        viewModelScope.launch {
            dao.insert(Cliente(nome = nome, email = email))
        }
    }
}

class ClienteViewModelFactory(private val dao: ClienteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClienteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ClienteViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
