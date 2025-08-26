package com.benildosilva.apprecitas

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.Serializable


class DetalhesActivity : AppCompatActivity() {

    private lateinit var imgDetalhe : ImageView
    private lateinit var txtTituloDetalhe : TextView
    private lateinit var txtTempoDetalhe : TextView
    private lateinit var txtReceitaDetalhe : TextView
    private lateinit var btnVoltar : Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)

        imgDetalhe = findViewById(R.id.imgDetalhe)
        txtTempoDetalhe = findViewById(R.id.txtTempoDetalhe)
        txtTituloDetalhe = findViewById(R.id.txtTituloDetalhe)
        txtReceitaDetalhe = findViewById(R.id.txtReceitaDetalhe)
        btnVoltar = findViewById(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }


        val bundle = intent.extras
        if (bundle != null){
            val receita = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                bundle.getParcelable("receita",Receitas::class.java)
            } else {
                bundle.getParcelable("receita")
            }

           if (receita != null){
               imgDetalhe.setImageDrawable(
                   ContextCompat.getDrawable(this, receita.resIdImg)
               )

           }
            txtTituloDetalhe.text = receita?.titulo
            txtTempoDetalhe.text = receita?.tempo

            val listaIngredientes = receita?.ingredientes
            var textoIngredientes = ""

            if (listaIngredientes != null) {
                for (ingrediente in listaIngredientes){
                    textoIngredientes += "+ $ingrediente \n"

                }
            }
             txtReceitaDetalhe.text = textoIngredientes



        }

    }
}