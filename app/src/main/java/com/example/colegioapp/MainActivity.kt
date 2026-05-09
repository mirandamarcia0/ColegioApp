package com.example.colegioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val pagerState = rememberPagerState(pageCount = { 2 })

            HorizontalPager(state = pagerState) { page ->

                when (page) {
                    0 -> DemoScreen()
                    1 -> PerfilScreen()
                }
            }
        }
    }
}

@Composable
fun DemoScreen() {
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
                .background(Color(0xFF90CAF9))
                .padding(12.dp)
        )

        Row(
            modifier = Modifier
                .background(Color(0xFFA5D6A7))
                .padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Item 1", modifier = Modifier.background(Color(0xFFFFF59D)).padding(12.dp))
            Spacer(modifier = Modifier.width(24.dp))
            Text("Item 2", modifier = Modifier.background(Color(0xFFFFCC80)).padding(12.dp))
            Spacer(modifier = Modifier.width(24.dp))
            Text("Item 3", modifier = Modifier.background(Color(0xFFCE93D8)).padding(12.dp))
        }

        Text(
            text = "Pie de página",
            modifier = Modifier
                .background(Color(0xFFFFCDD2))
                .padding(12.dp)
        )
    }
}

@Composable
fun PerfilScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(Color(0xFFD0BCFF))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Juan Pérez",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Desarrollador Android apasionado por la tecnología y el diseño.",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Estadistica("150", "Posts")
            Estadistica("2.3K", "Seguidores")
            Estadistica("980", "Likes")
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
            ChipTexto("Ciclismo")
            ChipTexto("Programación")
            ChipTexto("UI/UX")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Proyectos Recientes",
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
                Text("App de Ciclismo", fontWeight = FontWeight.Bold)
                Text("Aplicación para rastrear rutas de ciclismo con mapas y estadísticas.")
                Button(onClick = {}, modifier = Modifier.padding(top = 8.dp)) {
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