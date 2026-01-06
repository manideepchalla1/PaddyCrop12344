package com.example.paddycrop.screens

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView

class PaddySolutionsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // IMPORTANT: use your actual layout file name here
        // If your file is fragment_paddy_solutions.xml, keep it like below.
        setContentView(R.layout.activity_paddy_solutions)

        // Toolbar back
        findViewById<MaterialToolbar>(R.id.toolbarPaddySolutions)
            .setNavigationOnClickListener { finish() }

        // Optional clicks (frontend only)
        findViewById<MaterialCardView>(R.id.cardChemicalTricyclazole).setOnClickListener { }
        findViewById<MaterialCardView>(R.id.cardChemicalValidamycin).setOnClickListener { }
        findViewById<MaterialCardView>(R.id.cardChemicalCopperOxychloride).setOnClickListener { }

        findViewById<MaterialCardView>(R.id.cardOrganicPseudomonas).setOnClickListener { }
        findViewById<MaterialCardView>(R.id.cardOrganicNeemOil).setOnClickListener { }
        findViewById<MaterialCardView>(R.id.cardOrganicTrichoderma).setOnClickListener { }

        findViewById<MaterialCardView>(R.id.cardFieldTips).setOnClickListener { }
    }
}
