package com.example.pedrapapeltesoura

import android.media.MediaPlayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import android.os.Bundle
import android.widget.Space
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.pedrapapeltesoura.ui.theme.PedraPapelTesouraTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PedraPapelTesouraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val mediaPlayer = remember {
        MediaPlayer.create(context, R.raw.sompedras) // nome do arquivo .wav
    }

    val opcoes = listOf(R.drawable.pedra, R.drawable.papel, R.drawable.tesoura)
    val nomes = listOf("Pedra", "Papel", "Tesoura")
    val scope = rememberCoroutineScope()

    ///variavel q vai armazenar qual img mostrar
    var currentImage by remember { mutableStateOf(R.drawable.pedra) }
    var resultadoText by remember { mutableStateOf("Resultado aparecerá aqui") }
    var jogando by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF6A11CB),
                        Color(0xFF2575FC)
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Pedra, Papel\nou Tesoura",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.SansSerif,
            color = Color.White,
            textAlign = TextAlign.Center,
            lineHeight = 40.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Image(
            painter = painterResource(id = currentImage),
            contentDescription = "Imagem do jogo",
            modifier = Modifier.size(150.dp)
        )

        Spacer(modifier= Modifier.height(30.dp))

        Text(
            text = resultadoText,
            fontSize = 20.sp,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(30.dp))


        Button(onClick = {
            if (!jogando) {
                jogando = true
                resultadoText = "Sorteando..."

                mediaPlayer.start()

                scope.launch {
                    repeat(10) {
                        val randomIndex = (0..2).random()
                        currentImage = opcoes[randomIndex]
                        delay(100)
                    }
                    val finalIndex = (0..2).random()
                    currentImage = opcoes[finalIndex]
                    resultadoText = "Você tirou ${nomes[finalIndex]}"
                    jogando = false
                }
            }
        },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF9800),
                contentColor = Color(0xFF0D47A1)
            )){
            Text("Jogar")
        }
    }
}

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        PedraPapelTesouraTheme {
            GameScreen()
        }
    }