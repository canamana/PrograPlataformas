package com.turis.lab4

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.turis.lab4.ui.theme.AppTheme
import java.time.LocalDate
import java.time.Year
import java.time.format.TextStyle
import java.util.Locale

//lab5
class RestaurantActivity : ComponentActivity() {

    private val userFullName = "Axel Cruz"
    private val bdayMonth = 12
    private val bdayDay = 9

    private val restaurantName = "Shibi"
    private val restaurantAddress = "Carretera a El Salvador, 6a avenida zona 14"
    private val restaurantHours = "8:00AM 7:00PM"
    private val foodType = "Comida japonesa"
    private val priceTier = "QQQ" // Carisimo por cierto
    private val lat = 14.6038
    private val lng = -90.4890

    private val playStoreUrl = "https://play.google.com/store/apps/details?id=com.whatsapp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                Surface { Screen(
                    // fecha de cumpleaños 2025
                    header = birthdayHeader(bdayDay, bdayMonth),
                    restaurantName = restaurantName,
                    address = restaurantAddress,
                    hours = restaurantHours,
                    onStart = {
                        Toast.makeText(this, userFullName, Toast.LENGTH_SHORT).show()
                    },
                    onDetails = {
                        val msg = "$foodType\n$priceTier"
                        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
                    },
                    onDownload = {
                        startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse(playStoreUrl))
                        )
                    },
                    onDirections = {
                        val label = Uri.encode(restaurantName)
                        val uri = Uri.parse("geo:0,0?q=$lat,$lng($label)")
                        startActivity(Intent(Intent.ACTION_VIEW, uri))
                    }
                ) }
            }
        }
    }

    private fun birthdayHeader(day: Int, month: Int): Pair<String, String> {
        val date = LocalDate.of(Year.now().value, month, day)
        val localeEs = Locale("es", "ES")
        val dayName = date.dayOfWeek.getDisplayName(TextStyle.FULL, localeEs) // martes
        val monthName = date.month.getDisplayName(TextStyle.FULL, localeEs)   // diciembre
        val dateText = "$day de $monthName"
        val dayCapitalized = dayName.replaceFirstChar { if (it.isLowerCase()) it.titlecase(localeEs) else it.toString() }
        return dayCapitalized to dateText
    }
}

@Composable
private fun Screen(
    header: Pair<String, String>,
    restaurantName: String,
    address: String,
    hours: String,
    onStart: () -> Unit,
    onDetails: () -> Unit,
    onDownload: () -> Unit,
    onDirections: () -> Unit
) {
    val (dayText, dateText) = header
    val cs = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            // Banner de actualización
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cs.secondaryContainer)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(cs.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Download,
                        contentDescription = null,
                        tint = cs.onPrimary
                    )
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    "Actualización disponible",
                    color = cs.onSecondaryContainer,
                    modifier = Modifier.weight(1f),
                    fontSize = 16.sp
                )
                TextButton(onClick = onDownload) {
                    Text("Descargar")
                }
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // Cabecera con dia y fecha y botón "Terminar jornada"
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(dayText, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    Text(dateText, fontSize = 16.sp, color = cs.onSurfaceVariant)
                }
                OutlinedButton(onClick = { /* no-op */ }) {
                    Text("Terminar jornada")
                }
            }

            Spacer(Modifier.height(16.dp))

            // Tarjeta del restaurante
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(2.dp, RoundedCornerShape(8.dp)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            restaurantName,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = onDirections) {
                            Icon(Icons.Outlined.Directions, contentDescription = "Directions")
                        }
                    }
                    Text(
                        address,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        hours,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(onClick = onStart, shape = RoundedCornerShape(8.dp)) {
                            Text("Iniciar")
                        }
                        TextButton(onClick = onDetails) { Text("Detalles") }
                    }
                }
            }

            // espacio inferior para simular scroll
            Spacer(Modifier.weight(1f))
        }
    }
}
