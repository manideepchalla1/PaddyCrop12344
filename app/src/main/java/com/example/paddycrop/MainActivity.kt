package com.example.paddycrop.screens

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.paddycrop.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        if (savedInstanceState == null) {
            openFragment(HomeFragment(), addToBackStack = false)
            bottomNav.selectedItemId = R.id.nav_home
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    openFragment(HomeFragment(), addToBackStack = false)
                    true
                }

                R.id.nav_scan -> {
                    openFragment(CaptureLeafFragment(), addToBackStack = true)
                    true
                }

                R.id.nav_library -> {
                    openFragment(DiseaseListFragment(), addToBackStack = false)
                    true
                }

                R.id.nav_profile -> {
                    openFragment(ProfileFragment(), addToBackStack = false)
                    true
                }

                else -> false
            }
        }
    }

    private fun openFragment(fragment: Fragment, addToBackStack: Boolean) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.main_container, fragment)
            if (addToBackStack) addToBackStack(null)
            commit()
        }
    }
}
