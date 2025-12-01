package com.example.pdm_controlador_tarefas  // ✅ ADD PACKAGE

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> CadastroFragment()    // ✅ ATUALIZADO: InserirFragment → CadastroFragment
            1 -> ListaFragment()       // ✅ ATUALIZADO: VisualizarFragment → ListaFragment
            else -> CadastroFragment() // ✅ ATUALIZADO
        }
    }
}