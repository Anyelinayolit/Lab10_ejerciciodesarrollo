package com.example.ejerciciolab10.ejerciciola109

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

// 💜 PALETA DE COLORES PASTEL - EDICIÓN LILA AESTHETIC
val LilaFondoCanvas = Color(0xFFF5F3FF)   // Fondo lila blanquecino ultra suave
val LilaPuroCard = Color(0xFFFFFFFF)      // Blanco puro para resaltar las tarjetas
val LilaPastelBurbuja = Color(0xFFEDE9FE) // Lila claro para etiquetas
val LilaAestheticAccent = Color(0xFF8B5CF6)// Lila / Violeta vibrante aesthetic
val LilaSubtitulos = Color(0xFF7C3AED)     // Lila medio para textos secundarios
val TextoOscuroClaro = Color(0xFF1F2937)   // Gris oscuro neutro para lectura suave
val LilaRojoBorrar = Color(0xFFFEE2E2)     // Toque rosa/rojo pastel suave para eliminar
val TextoRojoBorrar = Color(0xFFEF4444)    // Texto rojo de borrado

@Composable
fun ListaPictogramasScreen(navController: NavHostController, lista: SnapshotStateList<PictogramaModel>) {
    Scaffold(
        containerColor = LilaFondoCanvas,
        floatingActionButton = {
            FloatingActionButton(
                containerColor = LilaAestheticAccent,
                contentColor = Color.White,
                shape = RoundedCornerShape(22.dp),
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 3.dp),
                onClick = { navController.navigate("picNuevo") }
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar nueva actividad", modifier = Modifier.size(26.dp))
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "My Day Routine ✨",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuroClaro,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = "Visualiza tus actividades en tonos lavanda",
                    fontSize = 14.sp,
                    color = LilaSubtitulos,
                    modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
                )
            }

            if (lista.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay actividades hoy. ¡Disfruta! 🌸",
                            color = LilaSubtitulos,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            items(lista) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = LilaPuroCard),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.nameLocal,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextoOscuroClaro
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    color = LilaPastelBurbuja,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.wrapContentSize()
                                ) {
                                    Text(
                                        text = item.categoryLocal.ifEmpty { "General" },
                                        fontSize = 12.sp,
                                        color = LilaAestheticAccent,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                IconButton(
                                    onClick = { navController.navigate("picEditar/${item.id}") },
                                    colors = IconButtonDefaults.iconButtonColors(containerColor = LilaPastelBurbuja)
                                ) {
                                    Icon(Icons.Outlined.Edit, contentDescription = "Editar", tint = LilaAestheticAccent, modifier = Modifier.size(18.dp))
                                }
                                IconButton(
                                    onClick = { navController.navigate("picEliminar/${item.id}") },
                                    colors = IconButtonDefaults.iconButtonColors(containerColor = LilaRojoBorrar)
                                ) {
                                    Icon(Icons.Outlined.Delete, contentDescription = "Eliminar", tint = TextoRojoBorrar, modifier = Modifier.size(18.dp))
                                }
                            }
                        }

                        if (item.imagenesExtraidas.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                item.imagenesExtraidas.take(3).forEach { url ->
                                    AsyncImage(
                                        model = url,
                                        contentDescription = "Imagen de la actividad",
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(LilaFondoCanvas)
                                            .padding(6.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FormularioPictogramaScreen(navController: NavHostController, lista: SnapshotStateList<PictogramaModel>, pid: Int, servicio: PictogramaApiService) {
    val esNuevo = (pid == 0)
    var nombreInput by remember { mutableStateOf(if (esNuevo) "" else lista.find { it.id == pid }?.nameLocal ?: "") }
    var categoriaInput by remember { mutableStateOf(if (esNuevo) "" else lista.find { it.id == pid }?.categoryLocal ?: "") }
    var cargando by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LilaFondoCanvas)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                colors = IconButtonDefaults.iconButtonColors(containerColor = LilaPuroCard)
            ) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Volver atrás", tint = LilaAestheticAccent)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (esNuevo) "Nueva Actividad 💜" else "Modificar Tarea 📝",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextoOscuroClaro,
                letterSpacing = (-0.5).sp
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(
                value = nombreInput,
                onValueChange = { nombreInput = it },
                label = { Text("¿Qué vas a hacer?") },
                placeholder = { Text("Ej: Tomar té calientito") },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LilaPuroCard, RoundedCornerShape(18.dp))
            )

            OutlinedTextField(
                value = categoriaInput,
                onValueChange = { categoriaInput = it },
                label = { Text("Categoría / Momento del día") },
                placeholder = { Text("Ej: Relax / Noche") },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LilaPuroCard, RoundedCornerShape(18.dp))
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = LilaAestheticAccent, contentColor = Color.White),
            enabled = nombreInput.isNotBlank() && !cargando,
            onClick = {
                cargando = true
                coroutineScope.launch {
                    val urlsEncontradas = mutableListOf<String>()
                    try {
                        // SOLUCIÓN: Limpiamos los espacios y tomamos palabras sin importar si son cortas (ej. "Té", "TV", "Ir")
                        val palabras = nombreInput.trim().lowercase().split("\\s+".toRegex())
                            .filter { it.isNotBlank() }

                        for (palabra in palabras.take(3)) {
                            try {
                                val res = servicio.buscarPictograma(palabra.trim())
                                if (!res.isNullOrEmpty()) {
                                    urlsEncontradas.add("https://api.arasaac.org/api/pictograms/${res.first().id}")
                                }
                            } catch (apiError: Exception) {
                                apiError.printStackTrace() // Si falla la búsqueda de una palabra, continúa con las demás
                            }
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    } finally {
                        // SOLUCIÓN MAESTRA: Si la API falló o no halló imágenes, insertamos un pictograma por defecto (Reloj aesthetic: 5432)
                        // ¡Pero la actividad SE GUARDA SÍ O SÍ!
                        if (urlsEncontradas.isEmpty()) {
                            urlsEncontradas.add("https://api.arasaac.org/api/pictograms/5432")
                        }

                        if (esNuevo) {
                            val nuevoId = (lista.maxOfOrNull { it.id } ?: 0) + 1
                            lista.add(
                                PictogramaModel(
                                    id = nuevoId,
                                    nameLocal = nombreInput,
                                    categoryLocal = categoriaInput.ifBlank { "Rutina" },
                                    imagenesExtraidas = urlsEncontradas
                                )
                            )
                        } else {
                            val index = lista.indexOfFirst { it.id == pid }
                            if (index != -1) {
                                lista[index] = lista[index].copy(
                                    nameLocal = nombreInput,
                                    categoryLocal = categoriaInput.ifBlank { "Rutina" },
                                    imagenesExtraidas = urlsEncontradas
                                )
                            }
                        }
                        cargando = false
                        navController.popBackStack() // Regresa con los datos guardados
                    }
                }
            }
        ) {
            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.size(22.dp), color = Color.White, strokeWidth = 2.5.dp)
            } else {
                Text("Guardar Actividad ✨", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }

        OutlinedButton(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(18.dp),
            onClick = { navController.popBackStack() }
        ) {
            Text("Cancelar", fontSize = 16.sp, color = LilaSubtitulos, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun SkinnerEliminarScreen(navController: NavHostController, lista: SnapshotStateList<PictogramaModel>, pid: Int) {
    AlertDialog(
        onDismissRequest = { navController.popBackStack() },
        shape = RoundedCornerShape(26.dp),
        containerColor = LilaPuroCard,
        title = { Text("¿Quitar de la agenda?", fontWeight = FontWeight.Bold, color = TextoOscuroClaro) },
        text = { Text("Esta actividad desaparecerá de tu rutina diaria.", color = LilaSubtitulos) },
        confirmButton = {
            Button(
                colors = ButtonDefaults.buttonColors(containerColor = TextoRojoBorrar, contentColor = Color.White),
                shape = RoundedCornerShape(14.dp),
                onClick = {
                    lista.removeAll { it.id == pid }
                    navController.popBackStack()
                }
            ) { Text("Eliminar", fontWeight = FontWeight.SemiBold) }
        },
        dismissButton = {
            TextButton(
                onClick = { navController.popBackStack() }
            ) { Text("Conservar", color = TextoOscuroClaro, fontWeight = FontWeight.Medium) }
        }
    )
}