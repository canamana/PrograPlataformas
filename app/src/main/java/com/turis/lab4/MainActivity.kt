package com.turis.lab4

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turis.lab4.ui.theme.Lab4Theme
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                Surface(color = Color.White) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .padding(innerPadding)
                                .fillMaxSize()
                        ) {
                            PortadaUVG()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PortadaUVG() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .border(6.dp, Color(0xFF0C6B1F))
            .padding(8.dp)
    ) {
        // imagen del logo de la uvg difuminado y opaco
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            val blur = 16f
            Image(
                painter = painterResource(id = R.drawable.bg_logo),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize(0.85f)
                    .blur(16.dp) // cantidad de difuminado
                    .alpha(0.14f)
                    .align(Alignment.Center),
                colorFilter = ColorFilter.tint(  //tinte para que se logre ver la imagen de fondo
                    Color.Black.copy(alpha = 0.18f),
                    blendMode = BlendMode.SrcAtop
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Universidad del Valle\nde Guatemala",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 42.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(36.dp))

            Text(
                text = "Programación de plataformas\nmóviles, Sección 30",
                fontSize = 28.sp,
                lineHeight = 30.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                EtiquetaIzq("INTEGRANTES")
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                    Text("Axel Cruz", fontSize = 22.sp)
                    Text("Enya Galvez", fontSize = 22.sp)
                    Text("Javier", fontSize = 22.sp)
                }
            }

            Spacer(Modifier.height(28.dp))

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                EtiquetaIzq("CATEDRÁTICO")
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                    Text("Juan Carlos Durini", fontSize = 22.sp)
                }
            }

            Spacer(Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Axel Cruz", fontSize = 22.sp)
                Text("24656", fontSize = 22.sp)
            }
        }
    }
}

@Composable
private fun EtiquetaIzq(texto: String) {
    val bold = buildAnnotatedString {
        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(texto) }
    }
    Box(modifier = Modifier.padding(end = 12.dp)) {
        Text(text = bold, fontSize = 22.sp, lineHeight = 22.sp)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PortadaPreview() {
    Lab4Theme { PortadaUVG() }
}
