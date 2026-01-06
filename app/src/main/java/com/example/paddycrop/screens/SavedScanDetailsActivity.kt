package com.example.paddycrop.screens

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.example.paddycrop.databinding.ActivitySavedScanDetailsBinding

class SavedScanDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedScanDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedScanDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val args = Args.fromIntent(intent)
        bindUi(args)

        binding.btnViewDiseaseInfo.setOnClickListener {
            val diseaseIntent = DiseaseDetailsActivity.Args.createIntent(
                context = this,
                title = args.diseaseName,
                type = args.diseaseType,
                risk = args.riskLabel,
                imageRes = args.imageResId
            )
            startActivity(diseaseIntent)
        }
    }

    private fun bindUi(args: Args) {
        binding.ivScanHeaderImage.setImageResource(args.imageResId ?: R.drawable.img_preview_placeholder)
        binding.tvScanDiseaseName.text = args.diseaseName
        binding.tvScanDate.text = args.scannedOnText

        if (args.riskLabel.isNullOrBlank()) {
            binding.tvRiskChip.visibility = View.GONE
        } else {
            binding.tvRiskChip.visibility = View.VISIBLE
            binding.tvRiskChip.text = args.riskLabel

            val isMedium = args.riskLabel.contains("medium", ignoreCase = true)
            binding.tvRiskChip.setBackgroundResource(
                if (isMedium) R.drawable.bg_chip_risk_medium else R.drawable.bg_chip_risk_high
            )
            binding.tvRiskChip.setTextColor(
                getColor(if (isMedium) R.color.risk_medium_text else R.color.risk_high_text)
            )
        }

        binding.tvAccuracyValue.text = args.accuracyText
        binding.tvTreatmentName.text = args.treatmentName
        binding.tvTreatmentDose.text = args.treatmentDose

        binding.tvNote1.text = args.note1
        binding.tvNote2.text = args.note2
        binding.tvNote3.text = args.note3
    }

    data class Args(
        val diseaseName: String,
        val diseaseType: String,
        val scannedOnText: String,
        val riskLabel: String?,
        val accuracyText: String,
        val imageResId: Int?,
        val treatmentName: String,
        val treatmentDose: String,
        val note1: String,
        val note2: String,
        val note3: String
    ) {
        companion object {
            private const val EXTRA_DISEASE_NAME = "extra_scan_disease_name"
            private const val EXTRA_DISEASE_TYPE = "extra_scan_disease_type"
            private const val EXTRA_SCANNED_ON = "extra_scan_scanned_on"
            private const val EXTRA_RISK = "extra_scan_risk"
            private const val EXTRA_ACCURACY = "extra_scan_accuracy"
            private const val EXTRA_IMAGE_RES = "extra_scan_image_res"
            private const val EXTRA_TREATMENT_NAME = "extra_scan_treatment_name"
            private const val EXTRA_TREATMENT_DOSE = "extra_scan_treatment_dose"
            private const val EXTRA_NOTE_1 = "extra_scan_note_1"
            private const val EXTRA_NOTE_2 = "extra_scan_note_2"
            private const val EXTRA_NOTE_3 = "extra_scan_note_3"

            fun createIntent(context: Context, args: Args): Intent {
                return Intent(context, SavedScanDetailsActivity::class.java).apply {
                    putExtra(EXTRA_DISEASE_NAME, args.diseaseName)
                    putExtra(EXTRA_DISEASE_TYPE, args.diseaseType)
                    putExtra(EXTRA_SCANNED_ON, args.scannedOnText)
                    putExtra(EXTRA_RISK, args.riskLabel)
                    putExtra(EXTRA_ACCURACY, args.accuracyText)
                    putExtra(EXTRA_IMAGE_RES, args.imageResId ?: 0)
                    putExtra(EXTRA_TREATMENT_NAME, args.treatmentName)
                    putExtra(EXTRA_TREATMENT_DOSE, args.treatmentDose)
                    putExtra(EXTRA_NOTE_1, args.note1)
                    putExtra(EXTRA_NOTE_2, args.note2)
                    putExtra(EXTRA_NOTE_3, args.note3)
                }
            }

            fun fromIntent(intent: Intent): Args {
                val imageRes = intent.getIntExtra(EXTRA_IMAGE_RES, 0).takeIf { it != 0 }

                return Args(
                    diseaseName = intent.getStringExtra(EXTRA_DISEASE_NAME) ?: "Rice Blast",
                    diseaseType = intent.getStringExtra(EXTRA_DISEASE_TYPE) ?: "Fungal Disease",
                    scannedOnText = intent.getStringExtra(EXTRA_SCANNED_ON) ?: "Scanned on 15 Oct\n2024",
                    riskLabel = intent.getStringExtra(EXTRA_RISK),
                    accuracyText = intent.getStringExtra(EXTRA_ACCURACY) ?: "98%",
                    imageResId = imageRes,
                    treatmentName = intent.getStringExtra(EXTRA_TREATMENT_NAME) ?: "Tricyclazole 75 WP",
                    treatmentDose = intent.getStringExtra(EXTRA_TREATMENT_DOSE) ?: "0.6g per liter of water",
                    note1 = intent.getStringExtra(EXTRA_NOTE_1) ?: "Used disease-resistant seeds",
                    note2 = intent.getStringExtra(EXTRA_NOTE_2) ?: "Reduced nitrogen fertilizer",
                    note3 = intent.getStringExtra(EXTRA_NOTE_3) ?: "Improved field drainage"
                )
            }
        }
    }
}
