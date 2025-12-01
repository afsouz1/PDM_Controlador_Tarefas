package com.example.pdm_biblioteca

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LivroAdapter(
    private val lista: List<Livro>,
    private val onLivroClick: (Livro) -> Unit
) : RecyclerView.Adapter<LivroAdapter.VH>() {
    // --- 1. Classe ViewHolder (Mapeia os itens da tela) ---
    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtIdTitulo: TextView = itemView.findViewById(R.id.txtIdTitulo)
        val txtAutor: TextView = itemView.findViewById(R.id.txtAutor)
        val txtAno: TextView = itemView.findViewById(R.id.txtAno)
        init {
// Configura o clique no item inteiro
            itemView.setOnClickListener {
                val posicao = adapterPosition
                if (posicao != RecyclerView.NO_POSITION) {

                    onLivroClick(lista[posicao])
                }
            }
        }
    }
    // --- 2. onCreate: Inflar o Layout Customizado ---
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
// Agora usamos nosso arquivo R.layout.item_livro
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_livro, parent, false)

        return VH(view)

    }
    // --- 3. onBind: Popular os dados na View ---
    override fun onBindViewHolder(holder: VH, position: Int) {
        val livro = lista[position]
// Concatenamos ID e Título

        holder.txtIdTitulo.text = "#${livro.id} - ${livro.titulo}"
        holder.txtAutor.text = "Autor: ${livro.autor}"
        holder.txtAno.text = "Ano: ${livro.ano}"
    }
    // --- 4. getItemCount: Quantos itens existem? ---
    override fun getItemCount(): Int = lista.size
}