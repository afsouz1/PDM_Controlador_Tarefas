package com.example.pdm_controlador_tarefas

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaFragment : Fragment(R.layout.fragment_lista) {

    private lateinit var adapter: TarefaAdapter
    private lateinit var helper: TarefaHelper
    private lateinit var recycler: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recycler = view.findViewById(R.id.recyclerView)
        helper = TarefaHelper(requireContext())

        setupRecyclerView()
        carregarDados()
    }

    private fun setupRecyclerView() {
        recycler.layoutManager = LinearLayoutManager(context)
        adapter = TarefaAdapter(emptyList()) { tarefaClicada ->
            abrirPopupEdicao(tarefaClicada)
        }
        recycler.adapter = adapter
    }

    private fun carregarDados() {
        val listaTarefas = helper.listarTarefas()
        adapter = TarefaAdapter(listaTarefas) { tarefaClicada ->
            abrirPopupEdicao(tarefaClicada)
        }
        recycler.adapter = adapter
    }

    private fun abrirPopupEdicao(tarefa: Tarefa) {
        EditarDialog(tarefa) {
            // Recarregar lista quando o dialog fechar (após editar/excluir)
            carregarDados()
        }.show(parentFragmentManager, "editar")
    }

    override fun onResume() {
        super.onResume()
        // Recarregar dados sempre que o fragment voltar ao foco
        carregarDados()
    }
}