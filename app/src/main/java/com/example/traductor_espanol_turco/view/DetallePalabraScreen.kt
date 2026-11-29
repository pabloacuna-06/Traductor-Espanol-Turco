package com.example.traductor_espanol_turco.view

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.traductor_espanol_turco.model.Idioma
import com.example.traductor_espanol_turco.viewmodel.DetallePalabraViewModel
import com.example.traductor_espanol_turco.viewmodel.ErrorDetalle
import com.example.traductor_espanol_turco.viewmodel.EstadoAudio

/**
 * Muestra la traducción, las frases y las opciones para practicar con audio.
 * Todos los textos se muestran en el idioma elegido al inicio.
 *
 * @param idioma idioma seleccionado por el usuario (español o turco).
 * @param esFavorito indica si la palabra está guardada como favorita.
 * @param onToggleFavorito permite agregar o quitar la palabra de favoritos.
 */
@Composable
fun DetallePalabraScreen(
    idioma: Idioma,
    esFavorito: Boolean,
    onToggleFavorito: (Int) -> Unit,
    onVolver: () -> Unit,
    viewModel: DetallePalabraViewModel = viewModel()
) {
    val esEspanol = idioma == Idioma.ESPANOL
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val palabra = estado.palabra

    // Texto del error actual en el idioma elegido
    val mensajeError = estado.error?.let { if (esEspanol) it.espanol else it.turco }

    // La tarjeta aparece suavemente al abrir una palabra.
    val opacidadTarjeta = remember(palabra?.id) { Animatable(0f) }

    LaunchedEffect(palabra?.id) {
        if (palabra != null) {
            opacidadTarjeta.animateTo(
                targetValue = 1f,
                animationSpec = tween(2000)
            )
        }
    }

    val permisoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido -> viewModel.onPermisoResultado(concedido) }

    val grabando = estado.estadoAudio == EstadoAudio.Grabando
    val reproduciendo = estado.estadoAudio == EstadoAudio.Reproduciendo

    // Animación: el indicador de grabación pulsa mientras se graba.
    val pulso = rememberInfiniteTransition(label = "pulso")
    val alphaPulso by pulso.animateFloat(
        initialValue = 1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(600), RepeatMode.Reverse),
        label = "alphaPulso"
    )
    val colorGrabar by animateColorAsState(
        targetValue = if (grabando) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
        animationSpec = tween(300),
        label = "colorGrabar"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (esEspanol) "Detalle de la palabra" else "Kelime detayı",
            style = MaterialTheme.typography.headlineMedium
        )

        if (palabra == null) {
            val error = estado.error ?: ErrorDetalle.PALABRA_NO_ENCONTRADA
            MensajeError(
                mensaje = if (esEspanol) error.espanol else error.turco,
                esEspanol = esEspanol
            )
            BotonVolver(esEspanol = esEspanol, onVolver = onVolver)
            return@Column
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .alpha(opacidadTarjeta.value)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    if (esEspanol) "Español" else "İspanyolca",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(palabra.espanol, style = MaterialTheme.typography.headlineMedium)
                Text(palabra.fraseEspanol, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(8.dp))
                Text(
                    if (esEspanol) "Turco" else "Türkçe",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(palabra.turco, style = MaterialTheme.typography.headlineMedium)
                Text(palabra.fraseTurco, style = MaterialTheme.typography.bodyLarge)
            }
        }

        // Agrega o quita la palabra de favoritos (al agregar, el teléfono vibra).
        OutlinedButton(
            onClick = { onToggleFavorito(palabra.id) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = if (esFavorito) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = null
            )
            Spacer(Modifier.padding(horizontal = 4.dp))
            Text(
                when {
                    esFavorito && esEspanol -> "Quitar de favoritos"
                    esFavorito -> "Favorilerden çıkar"
                    esEspanol -> "Agregar a favoritos"
                    else -> "Favorilere ekle"
                }
            )
        }

        Text(
            if (esEspanol) "Practica tu pronunciación" else "Telaffuzunu çalış",
            style = MaterialTheme.typography.titleMedium
        )

        if (grabando) {
            Text(
                if (esEspanol) "● Grabando..." else "● Kaydediliyor...",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.alpha(alphaPulso)
            )
        }
        if (reproduciendo) {
            Text(if (esEspanol) "Reproduciendo tu grabación..." else "Kaydın oynatılıyor...")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!grabando) {
                Button(
                    onClick = {
                        val tienePermiso = ContextCompat.checkSelfPermission(
                            context, Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (tienePermiso) {
                            viewModel.iniciarGrabacion()
                        } else {
                            permisoLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    enabled = !reproduciendo,
                    colors = ButtonDefaults.buttonColors(containerColor = colorGrabar),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (esEspanol) "Grabar" else "Kaydı başlat")
                }
            } else {
                Button(
                    onClick = { viewModel.detenerGrabacion() },
                    colors = ButtonDefaults.buttonColors(containerColor = colorGrabar),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (esEspanol) "Detener" else "Durdur")
                }
            }

            if (!reproduciendo) {
                OutlinedButton(
                    onClick = { viewModel.reproducir() },
                    enabled = estado.hayGrabacion && !grabando,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Text(if (esEspanol) "Reproducir" else "Oynat")
                }
            } else {
                OutlinedButton(
                    onClick = { viewModel.detenerReproduccion() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (esEspanol) "Detener" else "Durdur")
                }
            }
        }

        // Mensajes de error con ícono (permiso rechazado, errores de audio).
        AnimatedVisibility(
            visible = mensajeError != null,
            enter = fadeIn(tween(300)) + expandVertically(tween(300)),
            exit = fadeOut(tween(200)) + shrinkVertically(tween(200))
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                MensajeError(mensaje = mensajeError.orEmpty(), esEspanol = esEspanol)
                if (estado.permisoDenegado) {
                    OutlinedButton(onClick = {
                        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                            data = Uri.fromParts("package", context.packageName, null)
                        }
                        context.startActivity(intent)
                    }) {
                        Text(if (esEspanol) "Abrir ajustes de la app" else "Uygulama ayarlarını aç")
                    }
                }
            }
        }

        // Botón Volver al final, igual que en Perfil y Favoritos
        BotonVolver(esEspanol = esEspanol, onVolver = onVolver)
    }
}

@Composable
private fun BotonVolver(esEspanol: Boolean, onVolver: () -> Unit) {
    Button(
        onClick = onVolver,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(if (esEspanol) "Volver a palabras" else "Kelimelere dön")
    }
}

@Composable
private fun MensajeError(mensaje: String, esEspanol: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Warning,
            contentDescription = if (esEspanol) "Error" else "Hata",
            tint = MaterialTheme.colorScheme.error
        )
        Text(mensaje, color = MaterialTheme.colorScheme.error)
    }
}