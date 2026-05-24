package com.example.colegioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val pagerState = rememberPagerState(pageCount = { 6 })

            HorizontalPager(state = pagerState) { page ->
                when (page) {
                    0 -> Pantalla1Compose()
                    1 -> Pantalla2TareasCompletadas()
                    2 -> Pantalla3Cuadrantes()
                    3 -> Pantalla4Scaffold()
                    4 -> Pantalla5Distribucion()
                    5 -> Pantalla6Perfil()
                }
            }
        }
    }
}

@Composable
fun Pantalla1Compose() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Android,
            contentDescription = null,
            tint = Color(0xFF2E7D32),
            modifier = Modifier.size(90.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Jetpack Compose",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Herramienta moderna de Android que permite crear interfaces de usuario usando funciones composables en Kotlin.",
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            lineHeight = 26.sp
        )
    }
}

@Composable
fun Pantalla2TareasCompletadas() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFF2E7D32),
            modifier = Modifier.size(110.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "¡Todas las tareas completadas! :)",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Buen trabajo, Marcia.",
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun Pantalla3Cuadrantes() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(modifier = Modifier.weight(1f)) {
            Cuadrante(
                titulo = "Text",
                descripcion = "Muestra información en pantalla.",
                color = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )
            Cuadrante(
                titulo = "Image",
                descripcion = "Permite mostrar imágenes o recursos visuales.",
                color = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }

        Row(modifier = Modifier.weight(1f)) {
            Cuadrante(
                titulo = "Row",
                descripcion = "Organiza elementos horizontalmente.",
                color = Color(0xFFBDE0FE),
                modifier = Modifier.weight(1f)
            )
            Cuadrante(
                titulo = "Column",
                descripcion = "Organiza elementos verticalmente.",
                color = Color(0xFFC8E6C9),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun Cuadrante(
    titulo: String,
    descripcion: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = titulo,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Text(
            text = descripcion,
            textAlign = TextAlign.Center,
            fontSize = 15.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Pantalla4Scaffold() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ColegioApp") },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = null,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Favoritos") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    label = { Text("Ajustes") }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar actividad") },
                trailingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            )

            Button(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Crear")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = true, onCheckedChange = {})
                Text("Actividad completada")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(checked = true, onCheckedChange = {})
                Text("Notificaciones activas")
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Elemento visual",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Esta pantalla usa Scaffold, TopAppBar, BottomBar, botones, campos y tarjetas. :)"
                    )
                }
            }
        }
    }
}

@Composable
fun Pantalla5Distribucion() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Encabezado",
            modifier = Modifier
                .background(Color(0xFF90CAF9), RoundedCornerShape(8.dp))
                .padding(16.dp),
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFA5D6A7), RoundedCornerShape(12.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ItemColor("Item 1", Color(0xFFFFF59D))
            ItemColor("Item 2", Color(0xFFFFCC80))
            ItemColor("Item 3", Color(0xFFCE93D8))
        }

        Text(
            text = "Pie de página",
            modifier = Modifier
                .background(Color(0xFFFFCDD2), RoundedCornerShape(8.dp))
                .padding(16.dp),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ItemColor(texto: String, color: Color) {
    Text(
        text = texto,
        modifier = Modifier
            .background(color, RoundedCornerShape(8.dp))
            .padding(12.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
fun Pantalla6Perfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(115.dp)
                .clip(CircleShape)
                .background(Color(0xFFD0BCFF)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(70.dp),
                tint = Color(0xFF5E35B1)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Marcia Miranda",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Estudiante de MGADS <3",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp),
            fontSize = 15.sp
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Estadistica("6", "Pantallas")
            Estadistica("4", "Talleres")
            Estadistica("100%", "Actitud")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Button(onClick = {}) {
                Text("Seguir")
            }

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedButton(onClick = {}) {
                Text("Mensaje")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Intereses",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Start)
        )

        Row(
            modifier = Modifier.padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ChipTexto("Android")
            ChipTexto("Kotlin")
            ChipTexto("UI/UX")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Proyecto reciente",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Start)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "ColegioApp",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Aplicación para reforzar conceptos básicos de Jetpack Compose."
                )
                Button(
                    onClick = {},
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Ver más")
                }
            }
        }
    }
}

@Composable
fun Estadistica(numero: String, texto: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = numero, fontWeight = FontWeight.Bold)
        Text(text = texto)
    }
}

@Composable
fun ChipTexto(texto: String) {
    Text(
        text = texto,
        modifier = Modifier
            .background(Color(0xFFE0E0E0), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla1Compose() {
    Pantalla1Compose()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla2TareasCompletadas() {
    Pantalla2TareasCompletadas()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla3Cuadrantes() {
    Pantalla3Cuadrantes()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla4Scaffold() {
    Pantalla4Scaffold()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla5Distribucion() {
    Pantalla5Distribucion()
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla6Perfil() {
    Pantalla6Perfil()
}