package com.example.pdm_controlador_tarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(
    private val lista: List<Tarefa>,
    private val onTarefaClick: (Tarefa) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.VH>() {

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDescricao: TextView = itemView.findViewById(R.id.txtDescricao)
        val txtResponsavel: TextView = itemView.findViewById(R.id.txtResponsavel)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progressBar)
        val txtPorcentagem: TextView = itemView.findViewById(R.id.txtPorcentagem)

        init {
            // Configura o clique no item inteiro
            itemView.setOnClickListener {
                val posicao = adapterPosition
                if (posicao != RecyclerView.NO_POSITION) {
                    onTarefaClick(lista[posicao])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val tarefa = lista[position]

        // Preenche os dados na view
        holder.txtDescricao.text = tarefa.descricao
        holder.txtResponsavel.text = "Responsável: ${tarefa.responsavel}"

        // Configura a ProgressBar
        holder.progressBar.progress = tarefa.porcentagem
        holder.txtPorcentagem.text = "${tarefa.porcentagem}%"
    }

    override fun getItemCount(): Int = lista.size
}