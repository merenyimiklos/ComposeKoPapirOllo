package com.example.kopapirollo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kopapirollo.ui.theme.KoPapirOlloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoPapirOlloTheme {
                MaterialTheme {
                    RockPaperScissorsGame()
                }
            }
        }
    }
}
@Composable
fun RockPaperScissorsGame() {
    var playerChoice by remember { mutableStateOf("") }
    var computerChoice by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var wins by remember { mutableIntStateOf(0) }

    // Háttérszín az eredménytől függően
    val backgroundColor = when (result) {
        "Nyertél!" -> Color.Green
        "Vesztettél!" -> Color.Red
        "Döntetlen!" -> Color.Gray
        else -> Color.White
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Kő - Papír - Olló", fontSize = 28.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // Három külön gomb
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = {
                playerChoice = "Kő"
                computerChoice = getComputerChoice()
                result = determineResult(playerChoice, computerChoice)
                if (result == "Nyertél!") wins++
            }) {
                Text("Kő")
            }

            Button(onClick = {
                playerChoice = "Papír"
                computerChoice = getComputerChoice()
                result = determineResult(playerChoice, computerChoice)
                if (result == "Nyertél!") wins++
            }) {
                Text("Papír")
            }

            Button(onClick = {
                playerChoice = "Olló"
                computerChoice = getComputerChoice()
                result = determineResult(playerChoice, computerChoice)
                if (result == "Nyertél!") wins++
            }) {
                Text("Olló")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Eredmény kiírása
        Text("Te választottad: $playerChoice", fontSize = 20.sp)
        Text("Gép választása: $computerChoice", fontSize = 20.sp)
        Text(result, fontSize = 22.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // Győzelmek számláló
        Text("Győzelmeid száma: $wins", fontSize = 22.sp)
    }
}

// Gépi választás random 1–3 között
fun getComputerChoice(): String {
    val random = Random.nextInt(1, 4) // 1, 2 vagy 3
    return when (random) {
        1 -> "Kő"
        2 -> "Papír"
        else -> "Olló"
    }
}

// Eredmény logika
fun determineResult(player: String, computer: String): String {
    return if (player == computer) {
        "Döntetlen!"
    } else if (
        (player == "Kő" && computer == "Olló") ||
        (player == "Papír" && computer == "Kő") ||
        (player == "Olló" && computer == "Papír")
    ) {
        "Nyertél!"
    } else {
        "Vesztettél!"
    }
}