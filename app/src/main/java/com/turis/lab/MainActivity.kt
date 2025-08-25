package com.turis.lab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppUI() }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AppUI() {
    // estado simple
    var count by remember { mutableStateOf(0) }
    var incs by remember { mutableStateOf(0) }
    var decs by remember { mutableStateOf(0) }
    var maxVal by remember { mutableStateOf(0) }
    var minVal by remember { mutableStateOf(0) }

    // historial (valor, fueIncremento)
    val history = remember { mutableStateListOf<Pair<Int, Boolean>>() }

    fun pushHistory(newValue: Int, wasInc: Boolean) {
        history.add(newValue to wasInc)
        if (history.size == 1) {
            maxVal = newValue
            minVal = newValue
        } else {
            if (newValue > maxVal) maxVal = newValue
            if (newValue < minVal) minVal = newValue
        }
    }

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = Color.White) {
            // uso SpaceBetween para mantener el boton abajo sin weight
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // bloque superior (titulo, contador, stats, etiqueta historial)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Axel Arturo Cruz Lima",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        CircleIconButton(onClick = {
                            count -= 1
                            decs += 1
                            pushHistory(count, false)
                        })

                        Text(text = "$count", fontSize = 64.sp, fontWeight = FontWeight.Medium)

                        CircleIconButton(isPlus = true, onClick = {
                            count += 1
                            incs += 1
                            pushHistory(count, true)
                        })
                    }

                    Spacer(Modifier.height(16.dp))
                    Divider(thickness = 1.dp, color = Color(0xFFDFDFDF))
                    Spacer(Modifier.height(12.dp))

                    StatRow("Total incrementos:", incs)
                    StatRow("Total decrementos:", decs)
                    StatRow("Valor maximo:", maxVal)
                    StatRow("Valor minimo:", minVal)
                    StatRow("Total cambios:", incs + decs)

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Historial:",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, bottom = 8.dp)
                    )
                }

                // historial (grid sin weight)
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                ) {
                    FlowRow(
                        maxItemsInEachRow = 5,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        history.forEach { item ->
                            val value = item.first
                            val wasInc = item.second
                            HistoryChip(
                                text = value.toString(),
                                color = if (wasInc) Color(0xFF2E7D32) else Color(0xFFC62828)
                            )
                        }
                    }
                }

                // boton inferior (reiniciar)
                Button(
                    onClick = {
                        count = 0
                        incs = 0
                        decs = 0
                        maxVal = 0
                        minVal = 0
                        history.clear()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF3F568C),
                        contentColor = Color.White
                    )
                ) {
                    Text("Reiniciar")
                }
            }
        }
    }
}

@Composable
fun StatRow(label: String, value: Int) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(value.toString(), fontSize = 20.sp)
    }
}

@Composable
fun HistoryChip(text: String, color: Color) {
    Box(
        modifier = Modifier
            .size(width = 64.dp, height = 44.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun CircleIconButton(isPlus: Boolean = false, onClick: () -> Unit) {
    val bg = Color(0xFF3F568C)
    FilledIconButton(
        onClick = onClick,
        modifier = Modifier.size(56.dp),
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = bg,
            contentColor = Color.White
        )
    ) {
        if (isPlus) Icon(Icons.Default.Add, contentDescription = "plus")
        else Icon(Icons.Default.Remove, contentDescription = "minus")
    }
}
