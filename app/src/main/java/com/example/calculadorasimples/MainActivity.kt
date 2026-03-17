package com.example.calculadorasimples

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Calculadora()
        }
    }
}

@Composable
fun Calculadora() {
    var display by remember { mutableStateOf("0") }
    var numero1 by remember { mutableStateOf(0.0) }
    var operacao by remember {mutableStateOf("")}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally

        ) {
        Text(
            text = display,
            fontSize = 40.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.End
        )
        Column(
            modifier = Modifier.fillMaxWidth(0.9f), // controla largura da calculadora
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Row(modifier = Modifier.fillMaxWidth()) {
                BotaoCalculadora("7") { numero ->
                    display = if (display== "0") "7" else display+"7"
                }
                BotaoCalculadora("8") { numero ->
                    display = if (display== "0") "8" else display+"8"
                }
                BotaoCalculadora("9") { numero ->
                    display = if (display== "0") "9" else display+"9"
                }
                BotaoOperador("/")
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                BotaoCalculadora("4") { numero ->
                    display = if (display== "0") "4" else display+"4"
                }
                BotaoCalculadora("5") { numero ->
                    display = if (display== "0") "5" else display+"5"
                }
                BotaoCalculadora("6") { numero ->
                    display = if (display== "0") "6" else display+"6"
                }
                BotaoOperador("*")
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                BotaoCalculadora("1") { numero ->
                    display = if (display== "0") "1" else display+"1"
                }
                BotaoCalculadora("2") { numero ->
                    display = if (display== "0") "2" else display+"2"
                }
                BotaoCalculadora("3") { numero ->
                    display = if (display== "0") "3" else display+"3"
                }
                BotaoOperador("-"){
                    numero1 = display.toDouble()
                    operacao = "-"
                    display ="0"
                }
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                BotaoCalculadora("0") { numero ->
                    display = if (display== "0") "0" else display+"0"
                }
                BotaoOperador("C")
                BotaoOperador("=")
                BotaoOperador("+")
            }
        }
    }
}
@Composable
fun BotaoCalculadora(texto: String, onClick: (String) -> Unit){
    Button(
        onClick = {onClick (texto)},
        modifier = Modifier
            .padding(4.dp)
            .height(70.dp),
        colors = ButtonDefaults.buttonColors(
            Color.LightGray
        )
    ) {
        Text(texto, fontSize = 22.sp)
    }
}
@Composable
fun BotaoOperador(texto: String){
    Button(
        onClick = {},
        modifier = Modifier.padding(4.dp)
            .height(70.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF98800)
            )
    ) {
        Text(texto, fontSize = 22.sp, color= Color.White)
    }
}



