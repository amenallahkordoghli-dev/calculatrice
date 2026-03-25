package com.example.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication2.ui.theme.MyApplication2Theme
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            calculatrice()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun calculatrice() {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var res by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            TopAppBar(
                title ={Text("calculatrice")}
            )
        }
    ){
        paddingValues ->
        Column(
            modifier=Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            OutlinedTextField(
                value = number1,
                onValueChange = {number1= it},
                label={Text("Entrer le premier numero")},
                keyboardOptions = KeyboardOptions(keyboardType=KeyboardType.Number)

            )
            OutlinedTextField(
                value = number2,
                onValueChange = {number2= it},
                label={Text("Entrer le premier numero")},
                keyboardOptions = KeyboardOptions(keyboardType=KeyboardType.Number)

            )
            Text(
                text="resultat :$res",
                style=MaterialTheme.typography.titleMedium
            )
            Row(
                modifier=Modifier.fillMaxWidth(),
                horizontalArrangement=Arrangement.SpaceEvenly
            ){
                Button(onClick={
                    calcul(number1,number2,"+"){res=it}
                }){
                    Text("+")
                }
                Button(onClick={
                    calcul(number1,number2,"-"){res=it}
                }){
                    Text("-")
                }
                Button(onClick={
                    calcul(number1,number2,"*"){res=it}
                }){
                    Text("*")
                }
                Button(onClick={
                    calcul(number1,number2,"/"){res=it}
                }){
                    Text("/")
                }

            }
        }
    }
    
}
fun calcul(n1: String, n2: String, operation: String, onResult: (String) -> Unit) {

    val num1 = n1.toDoubleOrNull()
    val num2 = n2.toDoubleOrNull()

    if (num1 == null || num2 == null) {
        onResult("Entrée invalide")
        return
    }

    val res = when (operation) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> if (num2 != 0.0) num1 / num2 else return onResult("Division par zéro impossible")
        else -> 0.0
    }

    onResult(res.toString())
}

