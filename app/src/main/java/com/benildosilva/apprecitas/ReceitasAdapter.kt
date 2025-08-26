package com.benildosilva.apprecitas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ReceitasAdapter(
   val cliqueBotao : (Receitas)-> Unit
) : RecyclerView.Adapter<ReceitasAdapter.ReceitaViewHolder>() {

    private var listaReceitas = listOf<Receitas>()

    fun configurarLista (lista : List<Receitas>){
        listaReceitas = lista
        notifyDataSetChanged()


    }

    inner class ReceitaViewHolder( itemView: View) : RecyclerView.ViewHolder(itemView){

       private  var view : View
       private  var txtTitulo : TextView
       private  var txtTempo : TextView
       private  var imgRecita : ImageView
       private  var clItem : ConstraintLayout

       init {
           view = itemView
           txtTitulo = view.findViewById(R.id.textNome)
           txtTempo = view.findViewById(R.id.textTempo)
           imgRecita = view.findViewById(R.id.imgReceita)
           clItem = view.findViewById(R.id.cl_item)
       }

        fun bind(receitas: Receitas){
            txtTempo.text = receitas.tempo
            txtTitulo.text = receitas.titulo
            imgRecita.setImageDrawable(
                ContextCompat.getDrawable(view.context,receitas.resIdImg)
            )

            clItem.setOnClickListener {
                cliqueBotao(receitas)
            }


        }

    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ReceitaViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_receita,parent,false)

       return ReceitaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ReceitaViewHolder,
        position: Int
    ) {
        val receita = listaReceitas[position]
        holder.bind(receita)
    }

    override fun getItemCount(): Int {
       return listaReceitas.size
    }


}