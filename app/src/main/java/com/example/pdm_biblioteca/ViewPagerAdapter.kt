import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.pdm_biblioteca.InserirFragment
import com.example.pdm_biblioteca.VisualizarFragment

// Herda de FragmentStateAdapter para gerenciar fragmentos
class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    // Quantidade total de abas
    override fun getItemCount(): Int = 2

    // Retorna o Fragmento correto para cada posição
    override fun createFragment(position: Int): Fragment {
        return when (position) {

            0 -> InserirFragment() // Aba 1: Formulário
            1 -> VisualizarFragment() // Aba 2: Lista
            else -> InserirFragment() // Fallback

        }
    }
}