package com.example.trucoapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var pontoNos = 0;
    var pontoEles = 0;
    var truco = 3;
    var valorMao = 1;

    var controle = 0;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val naipesOuros = findViewById<ImageView>(R.id.imageView2)
        val botaoNos = findViewById<Button>(R.id.btnTrucoOuros)
        val botaoEles = findViewById<Button>(R.id.btnTrucoPaus)
        val botaoMenosN = findViewById<Button>(R.id.botaoMenosUmN)
        val botaoMenosE = findViewById<Button>(R.id.botaoMenosUmE)
        val naipesPaus = findViewById<ImageView>(R.id.imageView3)
        val placarNos = findViewById<TextView>(R.id.pontosNos)
        val placarEles = findViewById<TextView>(R.id.pontosNos2)
        val VitoriasNos = findViewById<TextView>(R.id.numVitNos)
        val VitoriasEles = findViewById<TextView>(R.id.numVitEles)
        val pontoPaus = findViewById<TextView>(R.id.txtPontosPaus)
        val pontoOuros = findViewById<TextView>(R.id.txtPontosOuro)
        var vitNos = VitoriasNos.text.toString().toInt()
        var vitEles = VitoriasEles.text.toString().toInt()
        botaoMenosE.setOnClickListener {
            if(pontoEles > 0) {
                pontoEles--
                placarEles.setText(pontoEles.toString())
            }
        }
        botaoMenosN.setOnClickListener {
            if(pontoNos > 0) {
                pontoNos--
                placarNos.setText(pontoNos.toString())
            }
        }
        naipesOuros.setOnClickListener {
           if(pontoNos + valorMao >= 12){
               pontoNos = 0;
               pontoEles = 0;
               placarNos.setText(pontoNos.toString())
               placarEles.setText(pontoEles.toString())
               vitNos++
               VitoriasNos.setText(vitNos.toString())
               valorMao = 1
               pontoOuros.setText("+" + valorMao.toString())
               pontoPaus.setText("+" + valorMao.toString())
               botaoNos.text = "TRUCO +3"
               botaoEles.text = "TRUCO +3"
           }else {
               pontoNos += valorMao
               placarNos.setText(pontoNos.toString())
               botaoNos.text = "TRUCO +3"
               botaoEles.text = "TRUCO +3"
               valorMao = 1
               pontoOuros.setText("+" + valorMao.toString())
               pontoPaus.setText("+" + valorMao.toString())
           }
            controle = 0
        }

        naipesPaus.setOnClickListener {
            if(pontoEles + valorMao >= 12){
                pontoNos = 0;
                pontoEles = 0;
                placarNos.setText(pontoNos.toString())
                placarEles.setText(pontoEles.toString())
                vitEles++
                VitoriasEles.setText(vitEles.toString())
                valorMao = 1
                pontoOuros.setText("+" + valorMao.toString())
                pontoPaus.setText("+" + valorMao.toString())
                botaoNos.text = "TRUCO +3"
                botaoEles.text = "TRUCO +3"
            }else {
                pontoEles += valorMao
                placarEles.setText(pontoEles.toString())
                botaoNos.text = "TRUCO +3"
                botaoEles.text = "TRUCO +3"
                valorMao = 1
                pontoOuros.setText("+" + valorMao.toString())
                pontoPaus.setText("+" + valorMao.toString())
            }
            controle = 0
        }
        botaoNos.setOnClickListener {
            if(valorMao >= 12){
            }
            else if(valorMao == 1){
                valorMao = truco
            }else {
                valorMao += truco
            }
            pontoOuros.setText("+" + valorMao.toString())
            pontoPaus.setText( "+" + valorMao.toString())
            botaoNos.text = "TRUCO +3"
            botaoEles.text = "TRUCO +3"
            controle++
            if (controle == 1){
                botaoNos.text= "SEIS LADRÃO +6"
                botaoEles.text = "SEIS LADRÃO +6"
            }
            else if (controle == 2){
                botaoNos.text= "NOVE PAPUDO +9"
                botaoEles.text = "NOVE PAPUDO +9"
            }
            else {
                botaoNos.text= "DOZE +12"
                botaoEles.text = "DOZE +12"
            }
        }
        botaoEles.setOnClickListener {
            if(valorMao >= 12){
            }
            else if(valorMao == 1){
                valorMao = truco
            }else {
                valorMao += truco
            }
            pontoOuros.setText("+" + valorMao.toString())
            pontoPaus.setText("+" + valorMao.toString())
            controle++
            if (controle == 1){
                botaoNos.text= "SEIS LADRÃO +6"
                botaoEles.text = "SEIS LADRÃO +6"
            }
            else if (controle == 2){
                botaoNos.text= "NOVE PAPUDO +9"
                botaoEles.text = "NOVE PAPUDO +9"
            }
            else {
                botaoNos.text= "DOZE +12"
                botaoEles.text = "DOZE +12"
            }
        }
    }
}