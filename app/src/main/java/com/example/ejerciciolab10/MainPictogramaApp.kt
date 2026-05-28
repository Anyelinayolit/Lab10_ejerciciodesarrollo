package com.example.ejerciciolab10.ejerciciola109

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun MainPictogramaApp() {
    val navController = rememberNavController()
    val listaActividades = remember { mutableStateListOf<PictogramaModel>() }

    // Configuración de Retrofit para conectarse con la API de ARASAAC
    val servicio = remember {
        Retrofit.Builder()
            .baseUrl("https://api.arasaac.org/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PictogramaApiService::class.java)
    }

    // Registro inicial de prueba (Aesthetic) para que la app no inicie vacía
    LaunchedEffect(Unit) {
        listaActividades.add(
            PictogramaModel(
                id = 1,
                nameLocal = "Cepillarme los dientes",
                categoryLocal = "Rutina de Mañana",
                imagenesExtraidas = listOf(
                    "https://api.arasaac.org/api/pictograms/2454", // Imagen real de un cepillo
                    "https://api.arasaac.org/api/pictograms/2457"  // Imagen real de unos dientes
                )
            )
        )
    }

    // Enrutador principal del CRUD
    NavHost(navController = navController, startDestination = "lista") {

        // 1. Pantalla Principal: Muestra la lista de tareas con sus imágenes abajo
        composable("lista") {
            ListaPictogramasScreen(navController, listaActividades)
        }

        // 2. Pantalla de Creación (CREATE): Formulario para añadir nuevas tareas
        composable("picNuevo") {
            FormularioPictogramaScreen(navController, listaActividades, pid = 0, servicio = servicio)
        }

        // 3. Pantalla de Edición (UPDATE): Recibe el ID de la tarea para modificarla
        composable(
            route = "picEditar/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0
            FormularioPictogramaScreen(navController, listaActividades, pid = id, servicio = servicio)
        }

        // 4. Pantalla de Eliminación (DELETE): Muestra el cuadro flotante de confirmación
        composable(
            route = "picEliminar/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStack ->
            val id = backStack.arguments?.getInt("id") ?: 0
            SkinnerEliminarScreen(navController, listaActividades, pid = id)
        }
    }
}