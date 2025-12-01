package com.example.pdm_controlador_tarefas

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.DialogFragment

class EditarDialog(
    private val tarefa: Tarefa,
    private val onTarefaAtualizada: () -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_editar, null)

        // Buscar elementos da view
        val edtDescricao = view.findViewById<EditText>(R.id.edtDescricao)
        val edtResponsavel = view.findViewById<EditText>(R.id.edtResponsavel)
        val seekBarPorcentagem = view.findViewById<SeekBar>(R.id.seekBarPorcentagem)
        val txtPorcentagem = view.findViewById<TextView>(R.id.txtPorcentagem)

        // Preencher campos com dados atuais
        edtDescricao.setText(tarefa.descricao)
        edtResponsavel.setText(tarefa.responsavel)
        seekBarPorcentagem.progress = tarefa.porcentagem
        txtPorcentagem.text = "${tarefa.porcentagem}%"

        // Atualizar texto quando SeekBar mudar
        seekBarPorcentagem.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                txtPorcentagem.text = "$progress%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        builder.setView(view)
            .setTitle("Editar Tarefa")
            .setPositiveButton("Salvar") { _, _ ->
                val helper = TarefaHelper(requireContext())
                val tarefaAtualizada = tarefa.copy(
                    descricao = edtDescricao.text.toString(),
                    responsavel = edtResponsavel.text.toString(),
                    porcentagem = seekBarPorcentagem.progress
                )

                val linhasAfetadas = helper.atualizarTarefa(tarefaAtualizada)
                if (linhasAfetadas > 0) {
                    Toast.makeText(context, "Tarefa atualizada!", Toast.LENGTH_SHORT).show()
                    onTarefaAtualizada()
                }
            }
            .setNegativeButton("Cancelar", null)
            .setNeutralButton("Excluir") { _, _ ->
                val helper = TarefaHelper(requireContext())
                helper.deletarTarefa(tarefa.id)
                Toast.makeText(context, "Tarefa excluída!", Toast.LENGTH_SHORT).show()
                onTarefaAtualizada()
            }

        return builder.create()
    }
}