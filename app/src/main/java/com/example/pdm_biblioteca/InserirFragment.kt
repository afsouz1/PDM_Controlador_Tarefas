package com.example.pdm_biblioteca

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.compose.material3.Button
import androidx.fragment.app.Fragment


class InserirFragment : Fragment(R.layout.fragment_inserir) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val btnSalvar = view.findViewById<Button>(R.id.btnSalvar)
        val helper = LivroHelper(requireContext())

        btnSalvar.setOnClickListener {

            val titulo = view.findViewById<EditText>(R.id.edtTitulo).text.toString()
            val autor = view.findViewById<EditText>(R.id.edtAutor).text.toString()
            val ano = view.findViewById<EditText>(R.id.edtAno).text.toString().toInt()
// Salva no Banco

            helper.inserirLivro(Livro(titulo = titulo, autor = autor, ano = ano))
            Toast.makeText(context, "Livro Salvo!", Toast.LENGTH_SHORT).show()
        }
    }
}