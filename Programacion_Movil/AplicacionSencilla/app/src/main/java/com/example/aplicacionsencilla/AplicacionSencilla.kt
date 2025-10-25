package com.example.aplicacionsencilla

import android.content.Context
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aplicacionsencilla.ui.theme.myShapes
import com.example.compose.AplicacionSencillaTheme

@Preview(
    name = "Modo-Claro",
    showBackground = true,
    uiMode = UI_MODE_NIGHT_NO
)
@Composable
fun AplicacionPreview() {
    AplicacionSencillaTheme {
        AplicacionSencilla()
    }
}


@Preview(
    name = "Modo-Oscuro",
    showBackground = true,
    backgroundColor = 0xFF252323,
    uiMode = UI_MODE_NIGHT_YES
)
@Composable
fun AplicacionPreviewOscuro(){
    AplicacionSencillaTheme {
        AplicacionSencilla()
    }
}



@Composable
fun AplicarBotones(
    context: Context,
    alCambiarTexto: (String) -> Unit,
) {
    var pulsarPrimerBoton by remember { mutableStateOf(true) }
    var pulsarBotonReset by remember { mutableStateOf(false) }

    Spacer(modifier = Modifier.height(5.dp))
    Row {
        Button(
            onClick = {
                //textoPrincipal = context.getString(R.string.botonPrincipalPulsado)
                alCambiarTexto(context.getString(R.string.botonPrincipalPulsado))
                pulsarPrimerBoton = false
                pulsarBotonReset = true
            },
            enabled = pulsarPrimerBoton
        ) {
            Text(text = context.getString(R.string.botonPrincipal))
        }
        Spacer(modifier = Modifier.padding(5.dp))
        Button(
            onClick = {
                //textoPrincipal = context.getString(R.string.textoPrincipal)
                alCambiarTexto(context.getString(R.string.textoPrincipal))

                pulsarPrimerBoton = true
                pulsarBotonReset = false

            },
            enabled = pulsarBotonReset
        ) {
            Text(text = context.getString(R.string.botonReseteo))
        }
    }
}

@Composable
fun CrearTarjetas(
    context: Context

) {
        LazyRow {
            items(10) { index ->
                Card(
                    shape = myShapes.medium,
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.padding(10.dp)
                ) {
                    Text(
                        text = context.getString(R.string.textoCartas) + "$index",
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }
        }
    }


@Composable
fun AplicacionSencilla(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var textoPrincipal by remember { mutableStateOf(context.getString(R.string.textoPrincipal)) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CrearTarjetas(
            context
        )

        Spacer(modifier = Modifier.height(5.dp))
        Row {
            Text(
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                text = textoPrincipal
            )
        }

        AplicarBotones(
            context,
            { parametro -> textoPrincipal = parametro }
        )
    }
}



