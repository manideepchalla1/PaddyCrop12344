package com.example.paddycrop.screens

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.google.android.material.button.MaterialButton

class DiseaseResultActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_IMAGE_URI = "image_uri"
        const val EXTRA_DISEASE_NAME = "disease_name"
        const val EXTRA_SEVERITY_LABEL = "severity_label"     // e.g. "High Severity"
        const val EXTRA_ACCURACY_LABEL = "accuracy_label"     // e.g. "98% Accuracy"

        // Optional: pass comma/newline separated strings if you don’t use Parcelable lists yet
        const val EXTRA_SYMPTOM_1 = "symptom_1"
        const val EXTRA_SYMPTOM_2 = "symptom_2"
        const val EXTRA_SYMPTOM_3 = "symptom_3"

        const val EXTRA_CHEM_TITLE = "chem_title"
        const val EXTRA_CHEM_DESC = "chem_desc"
        const val EXTRA_ORG_TITLE = "org_title"
        const val EXTRA_ORG_DESC = "org_desc"

        const val EXTRA_TIP_1 = "tip_1"
        const val EXTRA_TIP_2 = "tip_2"
        const val EXTRA_TIP_3 = "tip_3"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_disease_result)

        // Views
        val ivHeader = findViewById<ImageView>(R.id.ivResultHeaderImage)
        val tvDiseaseName = findViewById<TextView>(R.id.tvDiseaseName)
        val tvSeverityChip = findViewById<TextView>(R.id.tvSeverityChip)
        val tvAccuracy = findViewById<TextView>(R.id.tvAccuracy)

        val tvSymptom1 = findViewById<TextView>(R.id.tvSymptom1)
        val tvSymptom2 = findViewById<TextView>(R.id.tvSymptom2)
        val tvSymptom3 = findViewById<TextView>(R.id.tvSymptom3)

        val tvChemicalTitle = findViewById<TextView>(R.id.tvChemicalTitle)
        val tvChemicalDesc = findViewById<TextView>(R.id.tvChemicalDesc)
        val tvOrganicTitle = findViewById<TextView>(R.id.tvOrganicTitle)
        val tvOrganicDesc = findViewById<TextView>(R.id.tvOrganicDesc)

        val tvTip1 = findViewById<TextView>(R.id.tvTip1)
        val tvTip2 = findViewById<TextView>(R.id.tvTip2)
        val tvTip3 = findViewById<TextView>(R.id.tvTip3)

        val btnDone = findViewById<MaterialButton>(R.id.btnDone)

        // Data
        intent.getStringExtra(EXTRA_IMAGE_URI)?.let { uriStr ->
            runCatching { Uri.parse(uriStr) }.getOrNull()?.let { uri ->
                ivHeader.setImageURI(uri)
            }
        } // get extras from intent like this. [web:536]

        tvDiseaseName.text = intent.getStringExtra(EXTRA_DISEASE_NAME)
            ?: getString(R.string.sample_rice_blast)

        tvSeverityChip.text = intent.getStringExtra(EXTRA_SEVERITY_LABEL)
            ?: getString(R.string.severity_high_label)

        tvAccuracy.text = intent.getStringExtra(EXTRA_ACCURACY_LABEL)
            ?: getString(R.string.sample_accuracy)

        tvSymptom1.text = intent.getStringExtra(EXTRA_SYMPTOM_1) ?: getString(R.string.symptom_1)
        tvSymptom2.text = intent.getStringExtra(EXTRA_SYMPTOM_2) ?: getString(R.string.symptom_2)
        tvSymptom3.text = intent.getStringExtra(EXTRA_SYMPTOM_3) ?: getString(R.string.symptom_3)

        tvChemicalTitle.text = intent.getStringExtra(EXTRA_CHEM_TITLE) ?: getString(R.string.chemical_title)
        tvChemicalDesc.text = intent.getStringExtra(EXTRA_CHEM_DESC) ?: getString(R.string.chemical_desc)
        tvOrganicTitle.text = intent.getStringExtra(EXTRA_ORG_TITLE) ?: getString(R.string.organic_title)
        tvOrganicDesc.text = intent.getStringExtra(EXTRA_ORG_DESC) ?: getString(R.string.organic_desc)

        tvTip1.text = intent.getStringExtra(EXTRA_TIP_1) ?: getString(R.string.tip_1)
        tvTip2.text = intent.getStringExtra(EXTRA_TIP_2) ?: getString(R.string.tip_2)
        tvTip3.text = intent.getStringExtra(EXTRA_TIP_3) ?: getString(R.string.tip_3)

        // Actions
        btnDone.setOnClickListener { finish() }
    }
}
