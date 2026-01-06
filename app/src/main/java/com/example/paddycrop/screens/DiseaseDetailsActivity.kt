package com.example.paddycrop.screens

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.paddycrop.R
import com.example.paddycrop.databinding.ActivityDiseaseDetailsBinding

class DiseaseDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDiseaseDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDiseaseDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Back -> return to DiseaseListFragment (previous screen)
        binding.toolbarDiseaseDetails.setNavigationOnClickListener { finish() }

        val args = Args.fromIntent(intent)
        bindUi(args)
    }

    private fun bindUi(args: Args) {
        binding.tvDiseaseTitle.text = args.title ?: getString(R.string.sample_rice_blast)
        binding.tvDiseaseType.text = args.type ?: getString(R.string.sample_fungal_disease)

        binding.ivDiseaseHeader.setImageResource(args.imageRes ?: R.drawable.img_preview_placeholder)

        if (args.riskLabel.isNullOrBlank()) {
            binding.tvRiskChip.visibility = View.GONE
        } else {
            binding.tvRiskChip.visibility = View.VISIBLE
            binding.tvRiskChip.text = args.riskLabel
            binding.tvRiskChip.setBackgroundResource(args.riskBgDrawableRes)
            binding.tvRiskChip.setTextColor(getColor(args.riskTextColorRes))
        }

        binding.tvSymptomsDesc.text = args.symptoms ?: getString(R.string.sample_symptoms_desc)

        binding.tvCause1.text = args.cause1 ?: getString(R.string.cause_1)
        binding.tvCause2.text = args.cause2 ?: getString(R.string.cause_2)
        binding.tvCause3.text = args.cause3 ?: getString(R.string.cause_3)

        binding.tvSolution1Title.text = args.solution1Title ?: getString(R.string.solution_1_title)
        binding.tvSolution1Desc.text = args.solution1Desc ?: getString(R.string.solution_1_desc)
        binding.tvSolution2Title.text = args.solution2Title ?: getString(R.string.solution_2_title)
        binding.tvSolution2Desc.text = args.solution2Desc ?: getString(R.string.solution_2_desc)

        binding.tvPrevention1.text = args.prev1 ?: getString(R.string.prevention_1)
        binding.tvPrevention2.text = args.prev2 ?: getString(R.string.prevention_2)
        binding.tvPrevention3.text = args.prev3 ?: getString(R.string.prevention_3)
    }

    data class Args(
        val title: String?,
        val type: String?,
        val riskLabel: String?,
        val imageRes: Int?,
        val symptoms: String?,
        val cause1: String?,
        val cause2: String?,
        val cause3: String?,
        val solution1Title: String?,
        val solution1Desc: String?,
        val solution2Title: String?,
        val solution2Desc: String?,
        val prev1: String?,
        val prev2: String?,
        val prev3: String?,
        val riskBgDrawableRes: Int,
        val riskTextColorRes: Int
    ) {
        companion object {
            private const val EXTRA_TITLE = "extra_disease_title"
            private const val EXTRA_TYPE = "extra_disease_type"
            private const val EXTRA_RISK = "extra_disease_risk"
            private const val EXTRA_IMAGE_RES = "extra_disease_image_res"

            fun createIntent(
                context: Context,
                title: String,
                type: String,
                risk: String?,
                imageRes: Int?
            ): Intent {
                return Intent(context, DiseaseDetailsActivity::class.java).apply {
                    putExtra(EXTRA_TITLE, title)
                    putExtra(EXTRA_TYPE, type)
                    putExtra(EXTRA_RISK, risk)
                    putExtra(EXTRA_IMAGE_RES, imageRes ?: 0)
                }
            }

            fun fromIntent(intent: Intent): Args {
                val risk = intent.getStringExtra(EXTRA_RISK)
                val isMedium = (risk ?: "").contains("medium", ignoreCase = true)

                return Args(
                    title = intent.getStringExtra(EXTRA_TITLE),
                    type = intent.getStringExtra(EXTRA_TYPE),
                    riskLabel = risk,
                    imageRes = intent.getIntExtra(EXTRA_IMAGE_RES, 0).takeIf { it != 0 },

                    symptoms = null,
                    cause1 = null,
                    cause2 = null,
                    cause3 = null,
                    solution1Title = null,
                    solution1Desc = null,
                    solution2Title = null,
                    solution2Desc = null,
                    prev1 = null,
                    prev2 = null,
                    prev3 = null,

                    riskBgDrawableRes = if (isMedium) R.drawable.bg_chip_risk_medium else R.drawable.bg_chip_risk_high,
                    riskTextColorRes = if (isMedium) R.color.risk_medium_text else R.color.risk_high_text
                )
            }
        }
    }
}
