package com.example.paddycrop.screens

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.paddycrop.R
import com.google.android.material.appbar.MaterialToolbar

class DiseaseListFragment : Fragment(R.layout.fragment_disease_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<MaterialToolbar>(R.id.toolbarDiseases).setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        view.findViewById<View>(R.id.cardDiseaseRiceBlast).setOnClickListener {
            openDiseaseDetails(
                title = getString(R.string.sample_rice_blast),
                type = getString(R.string.sample_fungal_disease),
                risk = "High risk",
                imageRes = R.drawable.bg_disease_image_top
            )
        }

        view.findViewById<View>(R.id.cardDiseaseTungro).setOnClickListener {
            openDiseaseDetails(
                title = "Tungro",
                type = "Viral disease",
                risk = "Medium risk",
                imageRes = R.drawable.bg_disease_image_top
            )
        }

        view.findViewById<View>(R.id.cardDiseaseBlight).setOnClickListener {
            openDiseaseDetails(
                title = "Bacterial blight",
                type = "Bacterial disease",
                risk = "High risk",
                imageRes = R.drawable.bg_disease_image_top
            )
        }
    }

    private fun openDiseaseDetails(
        title: String,
        type: String,
        risk: String?,
        imageRes: Int?
    ) {
        val intent = DiseaseDetailsActivity.Args.createIntent(
            context = requireContext(),
            title = title,
            type = type,
            risk = risk,
            imageRes = imageRes
        )
        startActivity(intent)
    }
}
