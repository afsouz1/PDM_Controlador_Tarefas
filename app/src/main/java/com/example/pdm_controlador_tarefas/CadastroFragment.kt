package com.example.pdm_controlador_tarefas

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class CadastroFragment : Fragment(R.layout.fragment_cadastro) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSalvar = view.findViewById<Button>(R.id.btnSalvar)
        val edtDescricao = view.findViewById<EditText>(R.id.edtDescricao)
        val edtResponsavel = view.findViewById<EditText>(R.id.edtResponsavel)
        val seekBarPorcentagem = view.findViewById<SeekBar>(R.id.seekBarPorcentagem)
        val txtPorcentagem = view.findViewById<TextView>(R.id.txtPorcentagem)
        val helper = TarefaHelper(requireContext())

        // Atualizar texto da porcentagem quando SeekBar mudar
        seekBarPorcentagem.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                txtPorcentagem.text = "$progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnSalvar.setOnClickListener {
            val descricao = edtDescricao.text.toString()
            val responsavel = edtResponsavel.text.toString()
            val porcentagem = seekBarPorcentagem.progress

            // Validações
            if (descricao.isBlank() || responsavel.isBlank()) {
                Toast.makeText(context, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Salva no Banco
            helper.inserirTarefa(Tarefa(descricao = descricao, responsavel = responsavel, porcentagem = porcentagem))
            Toast.makeText(context, "Tarefa Salva!", Toast.LENGTH_SHORT).show()

            // Limpar campos
            edtDescricao.text.clear()
            edtResponsavel.text.clear()
            seekBarPorcentagem.progress = 0
            txtPorcentagem.text = "0%"
        }
    }
}