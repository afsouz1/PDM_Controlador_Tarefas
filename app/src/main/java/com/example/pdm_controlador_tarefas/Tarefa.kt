package com.example.pdm_controlador_tarefas

data class Tarefa(
    val id: Int = 0,
    val descricao: String,
    val responsavel: String,
    val porcentagem: Int // 0-100
)