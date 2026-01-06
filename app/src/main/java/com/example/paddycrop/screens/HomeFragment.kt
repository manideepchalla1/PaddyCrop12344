package com.example.paddycrop.screens

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.paddycrop.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Helper: switch bottom navigation tab (loads fragment in MainActivity listener)
        fun openTab(menuId: Int) {
            requireActivity()
                .findViewById<BottomNavigationView>(R.id.bottomNav)
                .selectedItemId = menuId
        }

        // Helper: open an Activity
        fun <T> openActivity(clazz: Class<T>) {
            startActivity(Intent(requireContext(), clazz))
        }

        // Home -> Scan tab
        view.findViewById<View>(R.id.cardScanCta).setOnClickListener {
            openTab(R.id.nav_scan)
        }

        // Home -> Diseases list (Library tab -> DiseaseListFragment)
        view.findViewById<View>(R.id.cardDiseaseInfo).setOnClickListener {
            openTab(R.id.nav_library)
        }
        view.findViewById<View>(R.id.layoutScanCta).setOnClickListener {
            openTab(R.id.nav_scan)
        }

        // Home -> Solutions (Activity)
        view.findViewById<View>(R.id.cardSolutions).setOnClickListener {
            openActivity(PaddySolutionsActivity::class.java)
        }

        // Home -> Fertilizer Guide (Activity)
        view.findViewById<View>(R.id.cardFertilizerGuide).setOnClickListener {
            openActivity(FertilizerGuideActivity::class.java)
        }

        // Home -> Saved Results (Activity)
        view.findViewById<View>(R.id.cardSavedResults).setOnClickListener {
            openActivity(SavedScansActivity::class.java)
        }
    }
}
