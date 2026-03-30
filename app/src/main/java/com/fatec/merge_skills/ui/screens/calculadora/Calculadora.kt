package com.fatec.merge_skills.ui.screens.calculadora

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import android.os.Parcelable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.parcelize.Parcelize


@Parcelize
data class Calculadora(
    val num1: Double,
    val num2: Double
) : Parcelable {

    fun somar() = num1 + num2
    fun subtrair() = num1 - num2
    fun multiplicar() = num1 * num2

    fun dividir(): Double {
        if (num2 == 0.0) throw ArithmeticException("Divisão por zero")
        return num1 / num2
    }
}

@Composable
fun CalculadoraScreen(modifier: Modifier = Modifier) {

    var resultado by remember {
        mutableStateOf("Selecione uma operação")
    }

    val calculadora = remember {
        Calculadora(10.0, 5.0)
    }

    CalculadoraContent(
        calculadora = calculadora,
        resultado = resultado,
        onCalcular = { operacao: String ->

            resultado = try {
                val res = when (operacao) {
                    "+" -> calculadora.somar()
                    "-" -> calculadora.subtrair()
                    "*" -> calculadora.multiplicar()
                    "/" -> calculadora.dividir()
                    else -> 0.0
                }
                "Resultado: $res"
            } catch (e: Exception) {
                "Erro"
            }
        },
        modifier = modifier
    )
}


@Composable
fun CalculadoraContent(
    calculadora: Calculadora,
    resultado: String,
    onCalcular: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = "Calculadora",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Num1: ${calculadora.num1}")
        Text("Num2: ${calculadora.num2}")

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = resultado,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        listOf("+", "-", "*", "/").forEach { op ->
            Button(
                onClick = { onCalcular(op) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text("Operação $op")
            }
        }
    }
}