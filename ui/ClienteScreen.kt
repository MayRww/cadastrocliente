package com.example.cadastrocliente.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.cadastrocliente.viewmodel.ClienteViewModel

@Composable
fun ClienteScreen(viewModel: ClienteViewModel) {
    val clientes by viewModel.clientes.collectAsState()

    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mensagemErro by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Cadastro de Cliente", style = MaterialTheme.typography.h6)

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            if (nome.isBlank() || email.isBlank()) {
                mensagemErro = "Preencha nome e email"
                return@Button
            }
            if (clientes.size >= 20) {
                mensagemErro = "Limite de 20 clientes atingido"
                return@Button
            }

            viewModel.addCliente(nome.trim(), email.trim())
            nome = ""
            email = ""
            mensagemErro = ""
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Adicionar Cliente")
        }

        if (mensagemErro.isNotEmpty()) {
            Text(mensagemErro, color = MaterialTheme.colors.error, modifier = Modifier.padding(top = 8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Clientes cadastrados (${clientes.size}):", style = MaterialTheme.typography.h6)

        clientes.forEach { cliente ->
            Text("- ${cliente.nome} (${cliente.email})")
        }
    }
}
