package com.example.calculadorasimples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Verde       = Color(0xFF39FF14)
val CinzaBtn    = Color(0xFF1E1E1E)
val VerdeEscuro = Color(0xFF003300)
val FundoApp    = Color(0xFF0A0A0A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Calculadora() }
    }
}

@Composable
fun Calculadora() {
    var display    by remember { mutableStateOf("0") }
    var expressao  by remember { mutableStateOf("") }
    var numero1    by remember { mutableStateOf(0.0) }
    var operacao   by remember { mutableStateOf("") }
    var novoNumero by remember { mutableStateOf(true) }

    fun apertarNumero(n: String) {
        display = if (novoNumero) n else display + n
        novoNumero = false
    }

    fun apertarVirgula() {
        if (novoNumero) { display = "0,"; novoNumero = false; return }
        if (!display.contains(",")) display += ","
    }

    fun apertarOperador(op: String, simbolo: String) {
        numero1 = display.replace(",", ".").toDoubleOrNull() ?: 0.0
        operacao = op
        expressao = "$display $simbolo"
        novoNumero = true
    }

    fun calcular() {
        val numero2 = display.replace(",", ".").toDoubleOrNull() ?: 0.0
        val resultado = when (operacao) {
            "+" -> numero1 + numero2
            "-" -> numero1 - numero2
            "*" -> numero1 * numero2
            "/" -> if (numero2 != 0.0) numero1 / numero2 else 0.0
            else -> numero2
        }
        expressao = "$expressao $display ="
        val str = if (resultado % 1 == 0.0) resultado.toLong().toString() else resultado.toString()
        display = str.replace(".", ",")
        operacao = ""
        novoNumero = true
    }

    fun porcentagem() {
        val v = display.replace(",", ".").toDoubleOrNull() ?: 0.0
        val r = v / 100.0
        display = if (r % 1 == 0.0) r.toLong().toString() else r.toString().replace(".", ",")
        novoNumero = true
    }

    fun apagar() {
        if (novoNumero || display.length <= 1) { display = "0"; novoNumero = true; return }
        display = display.dropLast(1)
    }

    fun limpar() {
        display = "0"; expressao = ""; numero1 = 0.0; operacao = ""; novoNumero = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoApp)
            .padding(12.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        // Display
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalAlignment = Alignment.End
        ) {
            if (expressao.isNotEmpty()) {
                Text(
                    text = expressao,
                    fontSize = 22.sp,
                    color = Verde.copy(alpha = 0.6f),
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
                )
            }
            Text(
                text = display,
                fontSize = 58.sp,
                color = Color.White,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                maxLines = 1
            )
        }

        // Botões
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotaoClear("C", Modifier.weight(1f)) { limpar() }
                BotaoOp("⌫",   Modifier.weight(1f)) { apagar() }
                BotaoOp("%",   Modifier.weight(1f)) { porcentagem() }
                BotaoOp("÷",   Modifier.weight(1f)) { apertarOperador("/", "÷") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotaoNum("7", Modifier.weight(1f)) { apertarNumero("7") }
                BotaoNum("8", Modifier.weight(1f)) { apertarNumero("8") }
                BotaoNum("9", Modifier.weight(1f)) { apertarNumero("9") }
                BotaoOp("×",  Modifier.weight(1f)) { apertarOperador("*", "×") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotaoNum("4", Modifier.weight(1f)) { apertarNumero("4") }
                BotaoNum("5", Modifier.weight(1f)) { apertarNumero("5") }
                BotaoNum("6", Modifier.weight(1f)) { apertarNumero("6") }
                BotaoOp("-",  Modifier.weight(1f)) { apertarOperador("-", "-") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotaoNum("1", Modifier.weight(1f)) { apertarNumero("1") }
                BotaoNum("2", Modifier.weight(1f)) { apertarNumero("2") }
                BotaoNum("3", Modifier.weight(1f)) { apertarNumero("3") }
                BotaoOp("+",  Modifier.weight(1f)) { apertarOperador("+", "+") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BotaoNum("0", Modifier.weight(2f)) { apertarNumero("0") }
                BotaoNum(",", Modifier.weight(1f)) { apertarVirgula() }
                BotaoOp("=",  Modifier.weight(1f)) { calcular() }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun BotaoNum(texto: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressionado by interaction.collectIsPressedAsState()
    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp)
            .border(1.5.dp, Verde, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (pressionado) Verde else CinzaBtn
        ),
        interactionSource = interaction,
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(texto, fontSize = 26.sp, color = if (pressionado) Color.Black else Color.White)
    }
}

@Composable
fun BotaoOp(texto: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressionado by interaction.collectIsPressedAsState()
    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp)
            .border(1.5.dp, Verde, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (pressionado) Verde else VerdeEscuro
        ),
        interactionSource = interaction,
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(texto, fontSize = 26.sp, color = if (pressionado) Color.Black else Verde)
    }
}

@Composable
fun BotaoClear(texto: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressionado by interaction.collectIsPressedAsState()
    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp)
            .border(1.5.dp, Color.Red, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (pressionado) Color.Red else Color(0xFF1A0000)
        ),
        interactionSource = interaction,
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(texto, fontSize = 26.sp, color = if (pressionado) Color.White else Color.Red)
    }
}