package com.example.laboratorio

import android.R
import android.os.Bundle
import android.renderscript.Sampler
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laboratorio.ui.theme.LaboratorioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val Nombre: MutableState<String> = remember { mutableStateOf("") }
            val Lista: MutableList<String> = remember { mutableListOf() }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                TextField(
                    value = Nombre.value,
                    onValueChange = { Nombre.value = it },
                    placeholder = {Text("Nombre")},
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Button(

                    onClick = {
                        Lista.add(Nombre.value)
                        Nombre.value = ""
                    }
                ) {
                    Text("Guardar")
                }
                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Listado")
                    Button(
                        onClick = {
                            Lista.clear()
                        }
                    ) {
                        Text("Eliminar listado")
                    }
                }
                Spacer(
                    modifier = Modifier.height(5.dp)
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .border(3.dp, Color.Black, RoundedCornerShape(3.dp))
                ) {
                    Lista.forEachIndexed { index, item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(5.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = item)
                            Text(text = (index + 1).toString())
                        }
                    }
                }
            }
        }
    }
}
