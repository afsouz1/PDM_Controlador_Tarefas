package com.example.pdm_biblioteca

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment


class EditarDialog(private val livro: Livro) : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_editar, null)
// Preencher campos com dados atuais
        val edtTitulo = view.findViewById<EditText>(R.id.edtTitulo)
        val edtAutor = view.findViewById<EditText>(R.id.edtAutor)
        val edtAno = view.findViewById<EditText>(R.id.edtAno)

        edtTitulo.setText(livro.titulo)
        edtAutor.setText(livro.autor)
        edtAno.setText(livro.ano.toString())
        builder.setView(view)
            .setTitle("Editar Livro")
            .setPositiveButton("Salvar") { _, _ ->

                val helper = LivroHelper(requireContext())
// Atualiza o objeto com novos dados
                val livroAtualizado = livro.copy(titulo = edtTitulo.text.toString(),autor = edtAutor.text.toString(),ano = edtAno.text.toString().toInt())

                helper.atualizarLivro(livroAtualizado) // UPDATE no SQLite
            }
            .setNegativeButton("Cancelar", null)
            .setNeutralButton("Excluir") { _, _ ->

                val helper = LivroHelper(requireContext())

                helper.deletarLivro(livro.id)
                Toast.makeText(context, "Livro excluído!", Toast.LENGTH_SHORT).show()
            }

        return builder.create()

    }
}