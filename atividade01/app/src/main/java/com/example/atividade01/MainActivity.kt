package com.example.atividade01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.atividade01.ui.theme.Atividade01Theme
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.widget.Toast

class MainActivity : ComponentActivity() {

    private var pontuacaoTimeA: Int = 0
    private var pontuacaoTimeB: Int = 0
    private var faltasTimeA: Int = 0
    private var faltasTimeB: Int = 0

    private lateinit var pTimeA: TextView
    private lateinit var pTimeB: TextView
    private lateinit var contadorFaltasA: TextView
    private lateinit var contadorFaltasB: TextView

    // Novas variáveis para os campos de texto dos nomes dos times
    private lateinit var nomeTimeA: EditText
    private lateinit var nomeTimeB: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.layout_main)

        pTimeA = findViewById(R.id.placarTimeA)
        pTimeB = findViewById(R.id.placarTimeB)
        contadorFaltasA = findViewById(R.id.contadorFaltasA)
        contadorFaltasB = findViewById(R.id.contadorFaltasB)

        // Vinculando os novos EditTexts
        nomeTimeA = findViewById(R.id.timeA)
        nomeTimeB = findViewById(R.id.timeB)

        val bTresPontosTimeA: Button = findViewById(R.id.tresPontosA)
        val bDoisPontosTimeA: Button = findViewById(R.id.doisPontosA)
        val bTLivreTimeA: Button = findViewById(R.id.tiroLivreA)
        val bFaltaTimeA: Button = findViewById(R.id.faltaTimeA)

        val bTresPontosTimeB: Button = findViewById(R.id.tresPontosB)
        val bDoisPontosTimeB: Button = findViewById(R.id.doisPontosB)
        val bTLivreTimeB: Button = findViewById(R.id.tiroLivreB)
        val bFaltaTimeB: Button = findViewById(R.id.faltaTimeB)

        val bReiniciar: Button = findViewById(R.id.reiniciarPartida)

        bTresPontosTimeA.setOnClickListener { adicionarPontos(3, "A") }
        bDoisPontosTimeA.setOnClickListener { adicionarPontos(2, "A") }
        bTLivreTimeA.setOnClickListener { adicionarPontos(1, "A") }
        bFaltaTimeA.setOnClickListener { adicionarFalta("A") }

        bTresPontosTimeB.setOnClickListener { adicionarPontos(3, "B") }
        bDoisPontosTimeB.setOnClickListener { adicionarPontos(2, "B") }
        bTLivreTimeB.setOnClickListener { adicionarPontos(1, "B") }
        bFaltaTimeB.setOnClickListener { adicionarFalta("B") }

        bReiniciar.setOnClickListener { reiniciarPartida() }
    }

    private fun adicionarPontos(pontos: Int, time: String) {
        if(time == "A") {
            pontuacaoTimeA += pontos
        } else {
            pontuacaoTimeB += pontos
        }
        atualizarPlacar(time)
    }

    private fun atualizarPlacar(time: String) {
        if (time == "A") {
            pTimeA.text = pontuacaoTimeA.toString()
        } else {
            pTimeB.text = pontuacaoTimeB.toString()
        }
    }

    private fun reiniciarPartida() {
        pontuacaoTimeA = 0
        pTimeA.text = pontuacaoTimeA.toString()
        pontuacaoTimeB = 0
        pTimeB.text = pontuacaoTimeB.toString()
        faltasTimeA = 0
        faltasTimeB = 0
        contadorFaltasA.text = "Faltas: 0"
        contadorFaltasB.text = "Faltas: 0"
        nomeTimeA.setText("")
        nomeTimeB.setText("")
        Toast.makeText(this,"Placar reiniciado",Toast.LENGTH_SHORT).show()
    }

    private fun adicionarFalta(time: String) {
        if (time == "A") {
            faltasTimeA++
            contadorFaltasA.text = "Faltas: $faltasTimeA"
        } else {
            faltasTimeB++
            contadorFaltasB.text = "Faltas: $faltasTimeB"
        }
    }
}