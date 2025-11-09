package com.alexiskang.appclima.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material.Text
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun TelaPrincipal() {
    val repositorio = remember { RepositorioClima() }
    var cidade by remember { mutableStateOf("Abelardo Luz") }
    var temperatura by remember { mutableStateOf<Float?>(null) }
    var umidade by remember { mutableStateOf<Int?>(null) }
    var descricao by remember { mutableStateOf<String?>(null) }
    var carregando by remember { mutableStateOf(false) }

    val escopo = rememberCoroutineScope()
    val chaveApi = "a3534947282f30ceb0bf4479553d8eb3"

    LaunchedEffect (Unit) {
        carregando = true
        escopo.launch {
            val resposta = repositorio.buscarClima(cidade, chaveApi)
            temperatura = resposta?.main?.temp
            umidade = resposta?.main?.humidity
            descricao = resposta?.weather?.firstOrNull()?.description
            carregando = false
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            carregando -> CircularProgressIndicator()
            temperatura == null -> Text("Erro ao obter dados ☁️")
            else -> Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(cidade, fontSize = 18.sp)
                Spacer(Modifier.height(8.dp))
                Text("${temperatura}°C", fontSize = 28.sp)
                Spacer(Modifier.height(6.dp))
                Text(descricao?.replaceFirstChar { it.uppercase() } ?: "", fontSize = 14.sp)
                Spacer(Modifier.height(4.dp))
                Text("Umidade: ${umidade}%", fontSize = 12.sp, textAlign = TextAlign.Center)
            }
        }
    }

}