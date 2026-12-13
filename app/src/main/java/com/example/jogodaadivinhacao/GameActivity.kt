package com.example.jogodaadivinhacao

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GameActivity : AppCompatActivity(){
 private var numeroSecreto = (1..100).random()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)
        val edtPalpite = findViewById<EditText>(R.id.edtPalpite)
        val btnChutar = findViewById<Button>(R.id.btnChutar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnReiniciar.setOnClickListener {
            numeroSecreto = (1..100).random()
            edtPalpite.text.clear()
            txtResultado.text = ""
        }

        btnChutar.setOnClickListener {
            val textoDigitado = edtPalpite.text.toString()
            val palpite = textoDigitado.toIntOrNull()
            if (palpite == null) {
                txtResultado.text = "Inválido"
                txtResultado.setTextColor(ContextCompat.getColor(this, R.color.texto_suave))
            } else if (palpite > numeroSecreto) {
                txtResultado.text = "Muito Alto! \uD83D\uDCC8"
                txtResultado.setTextColor(ContextCompat.getColor(this, R.color.vermelho))
            } else if (palpite < numeroSecreto) {
                txtResultado.text = "Muito Baixo! \uD83D\uDCC9"
                txtResultado.setTextColor(ContextCompat.getColor(this, R.color.azul))
            } else {
                txtResultado.text = "Acertou! \uD83C\uDF89"
                txtResultado.setTextColor(ContextCompat.getColor(this, R.color.verde))
            }
        }
    }
}