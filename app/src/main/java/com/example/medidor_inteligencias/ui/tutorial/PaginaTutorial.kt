package com.example.medidor_inteligencias.ui.tutorial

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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

data class PaginaTutorial(val titulo: String, val texto: String)
//Composable: una funcion que se puede llamar desde otra funcion
@Composable
fun TutorialScreen(
    modifier: Modifier = Modifier,
    onFinish: () -> Unit
) {
    val paginas = listOf(
        PaginaTutorial("Bienvenido", "Esta app mide tus inteligencias con preguntas cortas."),
        PaginaTutorial("Responde", "En cada pantalla elige la opción que mejor te describa."),
        PaginaTutorial("Resultados", "Al terminar verás tus puntajes y podrás compararlos.")
    )

    val pagerState = rememberPagerState(pageCount = { paginas.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // El "slider": se desliza con el dedo
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = paginas[page].titulo,
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = paginas[page].texto,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Puntitos indicadores
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(paginas.size) { index ->
                val actual = index == pagerState.currentPage
                Box(
                    modifier = Modifier
                        .size(if (actual) 12.dp else 8.dp)
                        .clip(CircleShape)
                        .background(
                            if (actual) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage - 1)
                    }
                },
                enabled = pagerState.currentPage > 0,
                modifier = Modifier.weight(1f)
            ) {
                Text("Anterior")
            }

            Button(
                onClick = {
                    if (pagerState.currentPage == paginas.lastIndex) {
                        onFinish()
                    } else {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    if (pagerState.currentPage == paginas.lastIndex) "Empezar"
                    else "Siguiente"
                )
            }
        }
    }
}


