package com.example.pdm_biblioteca

import ViewPagerAdapter
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
// Configura o Adapter (ViewPagerAdapter é uma classe que estende FragmentStateAdapter)

        viewPager.adapter = ViewPagerAdapter(this)
        viewPager.setCurrentItem(1, false)

// Liga as abas ao ViewPager

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Inserir"
                1 -> "Visualizar"
                else -> ""

            }
        }.attach()
    }
}