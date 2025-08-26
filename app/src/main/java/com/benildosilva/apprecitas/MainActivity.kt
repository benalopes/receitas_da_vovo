package com.benildosilva.apprecitas

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvReceitas : RecyclerView
    private lateinit var receitasAdapter: ReceitasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        rvReceitas = findViewById(R.id.Rv_Receitas)

        val lista = listOf(
            Receitas("Nhoque de pinhão","60 min",R.drawable.carne1,
                listOf("500g de pinhão cozido e descascado",
                    "500g de batatas médias cozidas",
                    "1 xícara de farinha de trigo (ou até dar o ponto)",
                    "1 ovo",
                    "Sal a gosto",
                    "Noz-moscada a gosto")),
            Receitas("Espaguete ao pesto com presunto","20 min",R.drawable.carne2,
                listOf("1 pacote de espaguete",
                    "1 xícara de folhas de manjericão fresco",
                    "1/2 xícara de queijo parmesão ralado",
                    "1/4 xícara de azeite extra virgem",
                    "2 dentes de alho",
                    "1/2 xícara de Presunto Marba picado",
                    "Sal e pimenta do reino a gosto")),
            Receitas("Pizza de calabresa e brócolis","60 min",R.drawable.carne3,
                listOf("1/2 cebola picada",
                    "1/2 colher de chá de açúcar",
                    "1/2 colher de chá de sal",
                    "1/2 xícara de água morna",
                    "1/2 xícara de queijo muçarela ralada",
                    "1 colher de chá de fermento biológico seco",
                    "1 colher de sopa de azeite",
                    "1 xícara de brócolis picado",
                    "1 xícara de farinha de trigo",
                    "200g de Linguiça Calabresa Seara")),
            Receitas("Conchiglione Recheado de Camarão ao Molho Picante ","50 min",R.drawable.carne4,
                listOf("1 embalagem de Camarão Descascado 60/80 ",
                    "500 g de conchiglione",
                    "2 colheres (sopa) de azeite",
                    "Sumo de 1 limão",
                    "1 colher de (sopa) de molho de alho",

                    "Para o creme de queijo",

                    "1 embalagem de cream cheese 150g",
                    "2 xícaras de (chá) de muçarela ralada",
                    "50g de manteiga",
                    "2 colheres de (sopa) de azeite",

                    "Para o molho de tomate picante com alecrim",

                    "2 colheres (sopa de azeite",
                    "1 cebola pequena picada",
                    "2 dentes de alho picados",
                    "1|2 pimenta dedo-de-moça picada",
                    "2 ramos de alecrim",
                    "2 latas de tomate pelado",
                    "1 xícara (chá) de queijo parmesão ralado",
                    "Sal a gosto")),
            Receitas("Macarrão com Camarão ","25 min",R.drawable.carne5,
                listOf("1 embalagem de Camarão Descascado Seara (80/100)",
                    "600g de espaguete cozido al dente",
                    "100g de manteiga",
                    "Suco de 2 limões sicilianos",
                    "6 dentes de alho laminados fino",
                    "Sal e pimenta do reino a gosto",
                    "Raspas de 1 limão siciliano",

                    "Para a farofa",

                    "6 fatias de pão de forma",
                    "2 ramos de tomilho debulhados",
                    "Azeite o quanto baste")),

        )
        receitasAdapter = ReceitasAdapter{receitas ->
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("receita",receitas)
            startActivity(intent)
        }
        rvReceitas.adapter = receitasAdapter
        receitasAdapter.configurarLista(lista)
        rvReceitas.layoutManager = LinearLayoutManager(this)

    }
}