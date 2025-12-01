package com.example.pdm_biblioteca

import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class VisualizarFragment : Fragment(R.layout.fragment_visualizar) {
    private lateinit var adapter: LivroAdapter
    private lateinit var helper: LivroHelper
    override fun onResume() {
        super.onResume()

        helper = LivroHelper(requireContext())

        val listaLivros = helper.listarLivros() // Busca do SQLite
        val recycler = requireView().findViewById<RecyclerView>(R.id.recyclerView)

        recycler.layoutManager = LinearLayoutManager(context)

// Passamos uma função lambda para tratar o clique no item

        adapter = LivroAdapter(listaLivros) { livroClicado ->
            abrirPopupEdicao(livroClicado)
        }
        recycler.adapter = adapter
    }
    private fun abrirPopupEdicao(livro: Livro) {
// Lógica para abrir o DialogFragment (Próximo slide)

        EditarDialog(livro).show(parentFragmentManager, "editar")
    }
}